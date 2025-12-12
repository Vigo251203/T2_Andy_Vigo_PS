Feature: Formulario de Práctica DemoQA

  @Exitoso
  Scenario: Registro exitoso con campos obligatorios
    Given que estoy en el formulario de práctica
    When ingreso nombre "Juan" y apellido "Perez"
    And ingreso el email "juan@test.com"
    And selecciono el genero "Male"
    And ingreso el número móvil "9876543212"
    And selecciono una fecha de nacimiento válida
    And selecciono el estado y la ciudad
    And hago clic en Submit
    Then debe aparecer el modal de confirmación
    And el título del modal debe ser "Thanks for submitting the form"
    And el modal debe mostrar el nombre completo "Juan Perez"

  @Adicionales
  Scenario: Registro con campos adicionales
    Given que estoy en el formulario de práctica
    When ingreso nombre "Ana" y apellido "Lopez"
    And ingreso el email "ana@test.com"
    And selecciono el genero "Female"
    And ingreso el número móvil "9123456782"
    And selecciono una fecha de nacimiento válida
    And selecciono el estado y la ciudad
    And selecciono el hobby "Music"
    And ingreso dirección "Avenida Siempre Viva 123"
    And hago clic en Submit
    Then debe aparecer el modal de confirmación

  @Incompleto
  Scenario: Validación de formulario incompleto
    Given que estoy en el formulario de práctica
    When ingreso nombre "" y apellido ""
    And hago clic en Submit
    Then los campos obligatorios deben mostrar borde rojo
