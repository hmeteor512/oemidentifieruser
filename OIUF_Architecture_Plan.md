# OEM Identity User Framework (OIUF)

## Mục tiêu

Xây dựng một framework trên AAOS (Android 15) để: - Boot trực tiếp vào
Android User tương ứng với KeyFob/CAN Identifier. - Không phụ thuộc ECU
response cho User HAL. - HMI có thể cấu hình mapping Identifier ↔
Android User. - Ít sửa AOSP, dễ rebase.

## Kiến trúc tổng thể

``` text
CarUserService
        │
UserHalService
        │
IUserHalBackend
        │
OemCarUserHal
        │
IdentityManager
        │
IdentityStore
   ┌────┴────┐
   ▼         ▼
IdentityCache IdentityRepository
                  │
             IdentityStorage
                  │
            SQLite/XML/Proto
```

Vehicle HAL/CAN cung cấp Identifier cho OemCarUserHal.

HMI truy cập IdentityManager thông qua Binder API (giai đoạn sau).

------------------------------------------------------------------------

# Kiến trúc module

## OemCarUserHal

-   Override getInitialUserInfo()
-   Override switchUser()
-   Lắng nghe Vehicle HAL
-   Resolve Identifier
-   Yêu cầu CarUserService switch user

## IdentityManager

Business logic: - bind() - unbind() - resolve() - findByUserId() -
notify listeners

## IdentityStore

Đồng bộ giữa Cache và Repository.

## IdentityCache

-   ConcurrentHashMap
-   Lookup O(1)

## IdentityRepository

CRUD, không chứa business logic.

## IdentityStorage

Persistence backend.

------------------------------------------------------------------------

# Domain Model

## IdentitySource

-   KEY_FOB
-   NFC
-   BLE
-   PHONE
-   FACE
-   UNKNOWN

## DriverIdentity

Đại diện cho định danh vật lý: - identifier - source

## DriverIdentityAssociation

Liên kết: - DriverIdentity - userId - lastUpdatedMillis

------------------------------------------------------------------------

# Luồng Boot

1.  Vehicle HAL nhận CAN.
2.  OemCarUserHal nhận Identifier.
3.  IdentityManager resolve User.
4.  UserHalService gọi getInitialUserInfo().
5.  OemCarUserHal trả về đúng Android User.
6.  CarUserService boot trực tiếp vào user đó.

------------------------------------------------------------------------

# Luồng Runtime Switch

CAN → OemCarUserHal → IdentityManager.resolve() →
CarUserService.switchAndroidUserFromHal()

------------------------------------------------------------------------

# Luồng HMI

Settings → IdentityManager.bind() → IdentityStore → Repository → Cache

------------------------------------------------------------------------

# Cấu trúc package

``` text
com/oem/car/identity
├── model
├── manager
├── repository
├── storage
├── cache
├── resolver
├── hal
├── api
└── vehicle
```

------------------------------------------------------------------------

# Roadmap

## Phase 1 -- Foundation

### Commit 1

-   IdentitySource
-   DriverIdentity
-   DriverIdentityAssociation

### Commit 2

-   IdentityCache

### Commit 3

-   IdentityStorage

### Commit 4

-   IdentityRepository

------------------------------------------------------------------------

## Phase 2 -- Business Layer

-   IdentityListener
-   IdentityManager
-   IdentityManagerImpl
-   IdentityStore
-   Unit Test

------------------------------------------------------------------------

## Phase 3 -- OemCarUserHal

-   IUserHalBackend
-   OemCarUserHal
-   Hook Vehicle HAL
-   getInitialUserInfo()
-   switchUser()

------------------------------------------------------------------------

## Phase 4 -- UserHal Integration

-   Refactor UserHalService dùng IUserHalBackend
-   DefaultUserHalBackend
-   OemCarUserHalBackend

------------------------------------------------------------------------

## Phase 5 -- HMI

-   IOemIdentityService.aidl
-   Binder Service
-   Settings integration

------------------------------------------------------------------------

## Phase 6 -- Validation

-   Boot timing
-   Multi-ECU
-   Multiple identities per user
-   CTS/VTS regression
-   Unit & integration tests

------------------------------------------------------------------------

# Nguyên tắc thiết kế

-   Không sửa CarUserService.
-   Không disable User HAL.
-   Thay implementation bằng OemCarUserHal.
-   Không phụ thuộc ECU response.
-   Business logic nằm trong IdentityManager.
-   Repository chỉ CRUD.
-   Cache là nguồn đọc chính.
-   Kiến trúc hướng tới dễ mở rộng cho BLE, NFC, Phone Key và Face.
