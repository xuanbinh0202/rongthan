@echo off
setlocal
cd /d "%~dp0\.."
set OUT=..\RongThanClient_PROTECTED
set KEY=doi-key-release-cua-ban
python tools\protect_client.py --output "%OUT%" --key "%KEY%"
if errorlevel 1 pause
pause
