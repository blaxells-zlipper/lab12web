# Lab 12 - Servicios registrados en Eureka

## Servicios creados

- `microservicios/eureka-server`: servidor Eureka en el puerto `8761`.
- `microservicios/categoria-service`: cliente Eureka y CRUD de categorias en el puerto `8082`.
- `microservicios/producto-service`: cliente Eureka, CRUD de productos y comunicacion con `categoria-service` usando OpenFeign en el puerto `8083`.
- `microservicios/cliente-service`: cliente Eureka y CRUD de clientes en el puerto `8084`.
- `microservicios/pedido-service`: cliente Eureka, registro de pedidos y comunicacion con `cliente-service` y `producto-service` usando OpenFeign en el puerto `8085`.

## Base de datos

Ejecutar en MySQL:

```sql
CREATE DATABASE IF NOT EXISTS bd_categoria_dev;
CREATE DATABASE IF NOT EXISTS bd_producto_dev;
CREATE DATABASE IF NOT EXISTS bd_cliente_dev;
CREATE DATABASE IF NOT EXISTS bd_pedido_dev;
```

Tambien esta disponible en `microservicios/crear-bases.sql`.

## Orden de ejecucion

Abrir una terminal por servicio:

Antes, en cada terminal donde ejecutes un servicio con MySQL:

```powershell
$env:MYSQL_PASSWORD="tu_password_mysql"
```

```powershell
cd C:\Users\Mauricio\Desktop\tecsupp\lab12web\microservicios\eureka-server
mvn spring-boot:run
```

```powershell
cd C:\Users\Mauricio\Desktop\tecsupp\lab12web\microservicios\categoria-service
mvn spring-boot:run
```

```powershell
cd C:\Users\Mauricio\Desktop\tecsupp\lab12web\microservicios\producto-service
mvn spring-boot:run
```

```powershell
cd C:\Users\Mauricio\Desktop\tecsupp\lab12web\microservicios\cliente-service
mvn spring-boot:run
```

```powershell
cd C:\Users\Mauricio\Desktop\tecsupp\lab12web\microservicios\pedido-service
mvn spring-boot:run
```

Luego abrir `http://localhost:8761` y verificar que aparezcan `CATEGORIA-SERVICE`, `PRODUCTO-SERVICE`, `CLIENTE-SERVICE` y `PEDIDO-SERVICE`.

## Pruebas en Postman

Primero crear una categoria:

`POST http://localhost:8082/api/categorias`

```json
{
  "nombre": "Tecnologia",
  "estado": "ACTIVO"
}
```

Listar categorias:

`GET http://localhost:8082/api/categorias`

Crear producto:

`POST http://localhost:8083/api/productos`

```json
{
  "nombre": "Laptop",
  "precio": 2500,
  "stock": 10
}
```

Listar productos:

`GET http://localhost:8083/api/productos`

Si envias `categoriaId`, la respuesta del producto incluye el objeto `categoria` obtenido desde `categoria-service`. Para la prueba de pedidos no es obligatorio.

Crear cliente:

`POST http://localhost:8084/api/clientes`

```json
{
  "nombre": "Carlos",
  "apellidos": "Ramirez",
  "direccion": "Av. Lima 123",
  "estado": "ACTIVO",
  "nro_dni": "12345678"
}
```

Crear pedido:

`POST http://localhost:8085/api/pedidos`

```json
{
  "clienteId": 1,
  "productoId": 1,
  "cantidad": 2
}
```

Consultar pedido completo:

`GET http://localhost:8085/api/pedidos/1`

La respuesta debe incluir los datos del pedido, el cliente consultado en `cliente-service` y el producto consultado en `producto-service`.

Cambiar estado del pedido:

- `PATCH http://localhost:8085/api/pedidos/1/pendiente`
- `PATCH http://localhost:8085/api/pedidos/1/atendido`
- `PATCH http://localhost:8085/api/pedidos/1/anular`
