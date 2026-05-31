INSERT INTO persona (nombre, cedula, telefono, correo, usuario, contrasena) VALUES
                                                                                ('Carlos Rodriguez', '12345678', '3001112233', 'carlos@restaurante.com', 'carlos', '1234'),
                                                                                ('Marcos Fernandez',  '23456789', '3002223344', 'marco@restaurante.com',  'marco',  '1234'),
                                                                                ('Ana Gómez',        '34567890', '3003334455', 'ana@restaurante.com',    'ana',    '1234'),
                                                                                ('Miguel Quiroga',   '45678901', '3004445566', 'miguel@restaurante.com', 'miguel', '1234'),
                                                                                ('Laura López',      '56789012', '3005556677', 'laura@restaurante.com',  'laura',  '1234');

INSERT INTO gerente (id) VALUES (1);

INSERT INTO empleado (id, fecha_vinculacion, hora_ingreso, hora_salida) VALUES
                                                                            (2, '2023-01-15', '08:00:00', '16:00:00'),
                                                                            (3, '2023-03-20', '08:00:00', '16:00:00'),
                                                                            (4, '2022-06-10', '07:00:00', '15:00:00');

INSERT INTO chef (id, salario) VALUES (2, 3500000), (3, 3200000);

INSERT INTO mesero (id, salario) VALUES (4, 1800000);

INSERT INTO cliente (id, mesero_id) VALUES (5, 4);

INSERT INTO ingrediente (descripcion, cantidad_stock) VALUES
                                                          ('Vacío',      35),
                                                          ('Tomate',           18),
                                                          ('Pechuga de pollo', 25),
                                                          ('Papa',             40),
                                                          ('Arroz',            50),
                                                          ('Ensalada mixta',   20);

INSERT INTO despensa (gerente_id) VALUES (1);

UPDATE ingrediente SET despensa_id = 1 WHERE id IN (1,2,3,4,5,6);

INSERT INTO receta (nombre_receta, descripcion_proceso, chef_id) VALUES
                                                                     ('Asado', 'Sazonar el lomo con sal y pimienta. Cocinar a la parrilla 30 min por lado.', 2),
                                                                     ('Pollo al horno',      'Marinar el pollo con ajo y limón. Hornear a 180°C por 45 minutos.', 3);

INSERT INTO receta_ingrediente (receta_id, ingrediente_id) VALUES
                                                               (1,1),(1,4),(1,6),(2,3),(2,2),(2,5);

INSERT INTO alimento (nombre, precio, plato_fuerte, receta_id) VALUES
                                                                   ('Asado', 38000, 'ASADO',       1),
                                                                   ('Pollo al horno',      32000, 'POLLO_ASADO', 2);

INSERT INTO alimento (nombre, precio, bebida) VALUES
                                                  ('Jugo natural', 8000, 'JUGO_NATURAL'),
                                                  ('Gaseosa',      5000, 'GASEOSA');

INSERT INTO alimento (nombre, precio, postre) VALUES
                                                  ('Brownie',     9000, 'BROWNIE'),
                                                  ('Cheesecake', 10000, 'CHEESECAKE');

INSERT INTO alimento (nombre, precio, adicional) VALUES
                                                     ('Papa frita', 7000, 'PAPA_FRITA'),
                                                     ('Ensalada',   6000, 'ENSALADA');

INSERT INTO menu (gerente_id) VALUES (1);

UPDATE alimento SET menu_id = 1 WHERE id IN (1,2,3,4,5,6,7,8);

INSERT INTO pedido (cliente_id, mesero_id, fecha_pedido, hora_pedido, precio_total_pedido, estado) VALUES
                                                                                                       (5, 4, '2025-10-15', '13:45:00', 62000, 0),
                                                                                                       (5, 4, '2025-10-16', '20:00:00', 47000, 1);

INSERT INTO pedido_alimento (pedido_id, alimento_id) VALUES
                                                         (1,1),(1,3),(1,5),(1,7),(2,2),(2,4),(2,6);