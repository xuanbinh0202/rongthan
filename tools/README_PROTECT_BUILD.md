# Tool đóng gói client release

## Mục tiêu

Tool này tạo một bản client release riêng, không đụng vào bản source dev chính.

Nó làm 5 việc:

1. Copy project sang thư mục release.
2. Rename source code trong `core/src` trên bản release copy: class/file/method/local variable. Field để ProGuard/R8 rename ở bytecode để tránh lỗi reference source.
3. Pack và mã hóa toàn bộ `assets/resource` thành `assets/resource/rt_assets.pack`.
4. Patch loader `Rms.GetInternal(...)` để asset cũ vẫn load bằng đường cũ, nhưng dữ liệu được đọc từ file pack.
5. Vẫn bật thêm obfuscation/rename bytecode cho desktop bằng ProGuard và Android release bằng R8/ProGuard.

## Cách chạy trên Windows

Mở CMD tại thư mục gốc project rồi chạy:

```bat
python tools/protect_client.py --output ../RongThanClient_PROTECTED --key "doi-key-rieng-cua-ban" --source-rename full
```

Hoặc sửa biến `KEY` trong:

```bat
tools/protect_build.bat
```

rồi double click file `.bat`.

## Build desktop release

```bat
cd ../RongThanClient_PROTECTED
gradlew.bat desktop:dist
```

File cần đưa người chơi:

```text
desktop/build/libs/rongthan-obf.jar
```

Mapping rename source nằm ở:

```text
tools/protect_source_mapping.txt
```

Mapping rename ProGuard nằm ở:

```text
desktop/build/outputs/proguard/mapping.txt
```

Giữ file mapping này riêng, không gửi cho người chơi.

## Build Android release

```bat
cd ../RongThanClient_PROTECTED
gradlew.bat android:assembleRelease
```

APK release nằm trong:

```text
android/build/outputs/apk/release/
```

## Lưu ý quan trọng

- Bản dev vẫn giữ code/asset gốc để chỉnh sửa bình thường.
- Bản release mở `core/src` ra sẽ thấy code đã được rename.
- Bản release chỉ còn `rt_assets.pack` và các logo launcher được whitelist.
- Không đổi tên asset path trong code. Các lệnh như `GameCanvas.LoadImage("imgAdd.png")`, `Rms.GetInternal("Sounds/1.wav")` vẫn chạy như cũ.
- V4 có fix cho Android/iOS audio: `.wav/.mp3/.ogg` được giải mã ra cache local rồi trả về `Gdx.files.local(...)`, tránh lỗi backend audio không nhận `FileHandle` tự tạo.
- V4 vá thêm iOS/RoboVM: bỏ `java.time.*` và `java.util.Base64` trong `MySystem/Utils`, thay bằng API hợp RoboVM/LibGDX hơn để hết cảnh báo phantom class.
- Nếu đổi key, phải tạo lại bản protected mới.
- `mapping.txt` dùng để debug crash bản release, tuyệt đối không public.
