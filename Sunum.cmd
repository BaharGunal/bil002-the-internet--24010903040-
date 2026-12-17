@echo off
setlocal
pushd "%~dp0" || exit /b 1
call mvn.cmd test -Psunum "-Dcucumber.filter.tags=@K03 or @Y02"
set "result=%errorlevel%"
popd
if not "%result%"=="0" pause
exit /b %result%
