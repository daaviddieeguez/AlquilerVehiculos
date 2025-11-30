-- Inserción de categorías de vehículos
INSERT INTO categoria_vehiculo VALUES (1,'Económico');
INSERT INTO categoria_vehiculo VALUES (2,'Compacto');
INSERT INTO categoria_vehiculo VALUES (3,'SUV');
INSERT INTO categoria_vehiculo VALUES (4,'Pickup');
INSERT INTO categoria_vehiculo VALUES (5,'Limusina');
INSERT INTO categoria_vehiculo VALUES (6,'Deportivo');
INSERT INTO categoria_vehiculo VALUES (7,'Furgoneta');
INSERT INTO categoria_vehiculo VALUES (8,'Híbrido');
INSERT INTO categoria_vehiculo VALUES (9,'Eléctrico');

-- Inserción de vehículos
INSERT INTO vehiculo VALUES (1,'Toyota','Yaris','ABC-123',1);
INSERT INTO vehiculo VALUES (2,'Ford','Focus','XYZ-456',2);
INSERT INTO vehiculo VALUES (3,'Nissan','X-Trail','LMN-789',3);
INSERT INTO vehiculo VALUES (4,'Chevrolet','Colorado','QRS-111',4);
INSERT INTO vehiculo VALUES (5,'BMW','Serie 5','TUV-222',5);
INSERT INTO vehiculo VALUES (6,'Porsche','911','POR-911',6);
INSERT INTO vehiculo VALUES (7,'Mercedes','Sprinter','SPR-333',7);
INSERT INTO vehiculo VALUES (8,'Toyota','Prius','PRI-444',8);
INSERT INTO vehiculo VALUES (9,'Tesla','Model 3','TES-555',9);
INSERT INTO vehiculo VALUES (10,'Jeep','Wrangler','WRN-666',3);

-- Inserción de clientes
INSERT INTO cliente VALUES (1,'Antonio','Andújar');
INSERT INTO cliente VALUES (2,'Berta','Benítez');
INSERT INTO cliente VALUES (3,'Carlos','Colmenar');
INSERT INTO cliente VALUES (4,'Daniela','Donaire');
INSERT INTO cliente VALUES (5,'Esteban','Estrada');

-- Inserción de alquileres
INSERT INTO alquiler VALUES (1,3,2,'2026-04-17 10:15:00');
INSERT INTO alquiler VALUES (2,6,4,'2024-03-10 09:00:00');
INSERT INTO alquiler VALUES (3,9,5,'2026-04-18 14:30:00');
