@echo off
REM ============================================================
REM Script de ejecucion - Chat MVC con JavaFX (Windows)
REM ============================================================
REM Edita JAVAFX_LIB con la misma ruta que usaste en compilar.bat
REM ============================================================

SET JAVAFX_LIB=C:\javafx-sdk-17\lib

java --module-path "%JAVAFX_LIB%" ^
     --add-modules javafx.controls ^
     -cp bin ^
     ar.edu.unlu.chatmvc.aplicacion.Aplicacion

pause
