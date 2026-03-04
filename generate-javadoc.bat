@echo off
REM generate-javadoc.bat - intenta generar Javadoc con Maven o con javadoc si Maven no está disponible

@echo Generando Javadoc para el proyecto Club DAMA...

REM Comprobar si mvn está disponible
where mvn >nul 2>&1
if %ERRORLEVEL%==0 (
    echo Maven detectado. Ejecutando: mvn javadoc:javadoc
    mvn javadoc:javadoc
    exit /b %ERRORLEVEL%
)

REM Comprobar si javadoc está disponible
where javadoc >nul 2>&1
if %ERRORLEVEL%==0 (
    echo javadoc detectado. Ejecutando javadoc directamente...
    javadoc -d target/docs -sourcepath src -subpackages modelo;servicio;vista -encoding UTF-8 -charset UTF-8 -Xdoclint:none
    exit /b %ERRORLEVEL%
)

echo ERROR: ni Maven ni javadoc est�n disponibles en esta máquina.
echo - Instala JDK (incluye javadoc) o Maven y vuelve a ejecutar este script.
exit /b 1

