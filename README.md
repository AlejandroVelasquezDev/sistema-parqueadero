# Sistema de parqueadero

## Descripcion del proyecto

EL propósito del sistema es administrar de forma eficiente el control de entradas y salidas de vehículos en un parqueadero.
El sistema permite registrar el ingreso de diferentes tipos de vehículos (carro, moto y bicicleta), realizar el cobro
Apropiado según el tipo de vehículo, el tiempo de permanencia y mantener un registro histórico de todas las operaciones realizadas.
 
El sistema debe mostrar en todo momento cuántas plazas se encuentran disponibles, permitir buscar un vehículo por placa.


## Caracteristicas principales

Estas son algunas de las funciones claves del sistema de parqueadero.

- Registrar la entrada de un vehiculo
- Generar un tiquete con placa, fecha y hora de ingreso.
- Registrar una salida
- Obetener el numero de celdas disponibles en el parqueadero.
- Ver los vehiculos activos en el parqueadero.
- Ver el total de vehiculos que han pasado por el parqueadero (historial).
- Eliminar un registro activo en el parqueadero.
- Buscar un vehiculo por placa.
- Generar una factura con placa, total pago, fecha y hora de ingreso y salida.

## Instalacion pasos

Sigue estos pasos la instalar y ejecutar el proyecto en tu maquina local.

Asegura de tener instalado:

1. Java 17 o superior.
2. JDK
3. GIT
4. Un entorno de desarrollo.

### Instalacion

1. Clonar el respositorio
`` https://github.com/AlejandroVelasquezDev/sistema-parqueadero.git ``

2. Entrar al directorio del proyecto.
`` cd PARQUEADERO``

3. Ejecutar programa.

Una vez ejecutado el programa mostrara un menu interactivo.

`` ----Bienvenido al gestor del parqueadero-----``
`` Seleccione una opcion``
`` 1. Registrar entrada``
`` 2. Registrar salida``
`` 3. Buscar vehiculo``
`` 4. Ver plazas disponibles``
`` 5. Eliminar registro de activos``
`` 6. Ver todos los vehiculos activos``
`` 7. Ver todos los vehiculos en historial``
`` 8. Salir del sistema``


## Mundo problema

Un parqueadero  necesita gestionar el ingreso y salida de diferentes tipos de vehículos (carros, motos y bicicletas), pero actualmente todo se hace de forma manual.

Problemas Principales
1. Control de Espacio
 
No se sabe en tiempo real cuántas plazas están disponibles
Riesgo de aceptar más vehículos de los que caben
 
2. Registro Manual
 
Llevar control en papel de entradas/salidas es lento y propenso a errores
Difícil buscar información de un vehículo específico
 
3. Cálculo de Cobros
 
Calcular manualmente el tiempo de permanencia genera errores
Cada tipo de vehículo tiene tarifa diferente, lo que complica el cálculo
No hay comprobantes estandarizados para los clientes
 
4. Falta de Historial
 
No hay registro de los vehículos que han usado el servicio
Imposible generar reportes o estadísticas
