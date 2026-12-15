-- Datos de prueba. Claves: Admin123*  y  Vendedor123*
INSERT INTO usuario (nombre, correo, clave_hash, rol) VALUES
('Ana Administradora','admin@laesquina.test','$2b$10$PSGnegkNyfDmCGKRi.jb8uVVj8JBew27iJ1ZlnRtTYGAyXuTbVuSC','ADMINISTRADOR'),
('Victor Vendedor','vendedor@laesquina.test','$2b$10$b.VOPET4GVgm9/ioqyBk8OMqYNsEntBm.3A1LXC4TmR/xZXZHxFAe','VENDEDOR');
INSERT INTO categoria (nombre) VALUES ('Abarrotes'),('Bebidas'),('Aseo');
INSERT INTO producto (codigo,nombre,categoria_id,precio,stock,stock_minimo) VALUES
('P001','Arroz 500 g',1,2500,10,3),
('P002','Gaseosa 1.5 L',2,5800,20,5),
('P003','Jabon de barra',3,3200,4,5);
INSERT INTO proveedor (nombre,telefono) VALUES ('Distribuidora Central','3000000000');