@echo off
chcp 65001 > nul
echo 🚀 Blues Market 배포 시작...
echo ✅ firebase.json 업데이트 중...
(
echo {
echo   "hosting": {
echo     "public": "public",
echo     "ignore": ["firebase.json","**/.*","**/node_modules/**"],
echo     "rewrites": [
echo       {"source": "/junggo","destination": "/junggo/index.html"},
echo       {"source": "/junggo/**","destination": "/junggo/index.html"},
echo       {"source": "**","destination": "/index.html"}
echo     ]
echo   }
echo }
) > firebase.json
echo ✅ firebase.json 완료
echo 🔥 Firebase 배포 중...
call firebase deploy --only hosting
echo ✅ 배포 완료!
echo 👉 https://bluesmarkte.web.app/junggo
pause
