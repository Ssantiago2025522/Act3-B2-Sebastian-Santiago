drop database if exists sistema_ventas_in5bm;
create database sistema_ventas_in5bm;
use sistema_ventas_in5bm;

 create table Clientes (
 dpi_cliente int not null primary key,
 nombre_cliente varchar(50) not null,
 apellido_cliente varchar(50) not null,
 direccion varchar(100),
 estado int
);

 create table Usuarios (
 codigo_usuario int not null primary key auto_increment,
 username varchar(255) not null,
 password varchar(255) not null,
 email varchar(60),
 rol varchar(45),
 estado int
);

 create table Productos (
 codigo_producto int not null primary key auto_increment,
 nombre_producto varchar(60) not null,
 precio decimal(10,2) not null,
 stock int not null,
 estado int
);

 create table Ventas (
 codigo_venta int not null primary key auto_increment,
 fecha_venta date not null,
 total decimal(10,2) not null,
 estado int,
 Clientes_dpi_cliente int not null,
 Usuarios_codigo_usuario int not null,
 constraint fk_Ventas_Clientes foreign key (Clientes_dpi_cliente)
 references Clientes(dpi_cliente),
 constraint fk_Ventas_Usuarios foreign key (Usuarios_codigo_usuario)
 references Usuarios(codigo_usuario)
);

 create table DetalleVenta (
 codigo_detalle_venta int not null primary key auto_increment,
 cantidad int not null,
 precio_unitario decimal(10,2) not null,
 subtotal decimal(10,2) not null,
 Productos_codigo_producto int not null,
 Ventas_codigo_venta int not null,
 constraint fk_DetalleVenta_Productos foreign key (Productos_codigo_producto)
 references Productos(codigo_producto),
 constraint fk_DetalleVenta_Ventas foreign key (Ventas_codigo_venta)
 references Ventas(codigo_venta)
 );


