Feature: Inicio de sesion en QA Store

  Como administrador de QA Store
  Quiero que las cuentas bloqueadas no puedan iniciar sesion
  Para proteger el acceso de usuarios suspendidos

  Scenario: Usuario con credenciales validas pero cuenta bloqueada no puede ingresar
    Given Roberto intenta iniciar sesion con su cuenta bloqueada
    Then debe permanecer en la pagina de inicio de sesion
