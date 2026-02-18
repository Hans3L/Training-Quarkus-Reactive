-- V1.0.1__insertar_usuarios_demo.sql


-- 1. Usuario PICKER (Almacenero - Asigna pedidos)
INSERT INTO user_security (username, password, rol)
VALUES ('picker_user', '$2a$10$gBxCV4VGm5r2YodB/qUUG.2VkpBKheqNjCbQlCtOxhluR13I6Xps.', 'PICKER');

-- 2. Usuario OPERATOR (Operador - Crea envíos)
INSERT INTO user_security (username, password, rol)
VALUES ('operator_user', '$2a$10$gBxCV4VGm5r2YodB/qUUG.2VkpBKheqNjCbQlCtOxhluR13I6Xps.', 'OPERATOR');

-- 3. Usuario DELIVERY (Repartidor - Actualiza estado)
INSERT INTO user_security (username, password, rol)
VALUES ('delivery_user', '$2a$10$gBxCV4VGm5r2YodB/qUUG.2VkpBKheqNjCbQlCtOxhluR13I6Xps.', 'DELIVERY');