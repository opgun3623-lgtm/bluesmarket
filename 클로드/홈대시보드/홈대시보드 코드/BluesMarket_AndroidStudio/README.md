# Blues Market — Android Studio 적용 가이드

## 📁 폴더 구조
```
BluesMarket/
├── app/
│   ├── build.gradle              ← 복붙
│   └── src/main/
│       ├── AndroidManifest.xml   ← 복붙
│       ├── assets/
│       │   └── blues_market_home.html  ← 복붙 (중요!)
│       ├── java/com/bluesmarket/
│       │   └── MainActivity.kt   ← 복붙
│       └── res/
│           ├── layout/
│           │   └── activity_main.xml   ← 복붙
│           └── values/
│               ├── themes.xml    ← 복붙
│               └── strings.xml   ← 복붙
├── build.gradle                  ← 복붙
└── settings.gradle               ← 복붙
```

## 🚀 적용 순서 (신규 프로젝트)

1. Android Studio → New Project → Empty Views Activity
2. Language: Kotlin / Min SDK: API 21
3. 각 파일 내용을 아래 순서로 복붙:

   ① `settings.gradle`
   ② `build.gradle` (프로젝트)
   ③ `app/build.gradle`
   ④ `AndroidManifest.xml`
   ⑤ `res/values/themes.xml`
   ⑥ `res/values/strings.xml`
   ⑦ `res/layout/activity_main.xml`
   ⑧ `java/com/bluesmarket/MainActivity.kt`
   ⑨ `assets/blues_market_home.html` ← **assets 폴더에 복사**

4. assets 폴더 없으면: app/src/main 우클릭 → New → Folder → Assets Folder
5. Sync Now → Run

## ⚠️ 주의사항
- `blues_market_home.html`은 반드시 `app/src/main/assets/` 안에 있어야 함
- 인터넷 연결 필요 (외부 폰트/이미지 로드)
- package name `com.bluesmarket` 은 원하는 이름으로 변경 가능

## 🔧 HTML 수정
- `app/src/main/assets/blues_market_home.html` 파일만 수정하면 UI 업데이트
- 앱 재빌드 없이 HTML/CSS/JS 수정 가능

## 📱 JS ↔ Android 브릿지 사용법
```javascript
// HTML에서 Android 호출
AndroidBridge.showNativeToast("메시지")
AndroidBridge.goToScreen("login")

// Android에서 HTML JS 호출
webView.evaluateJavascript("BlueBridge.setUser('홍길동', '')", null)
```
