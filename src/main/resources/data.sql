INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo) VALUES ('Los Llanos', 'Cuevas del Almanzora', 12.50, 'OLIVAR');
INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo) VALUES ('El Saltador', 'Huércal-Overa', 8.30, 'ALMENDRO');
INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo) VALUES ('Cañada del Agua', 'Vera', 6.80, 'CITRICOS');
INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo) VALUES ('Cerro Blanco', 'Pulpí', 5.40, 'PISTACHO');
INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo) VALUES ('Las Norias', 'Níjar', 3.20, 'TOMATES');
INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo) VALUES ('La Ballabona', 'Antas', 4.10, 'VINEDO');

INSERT INTO sensor (codigo, tipo, fecha_instalacion, parcela_id) VALUES ('HS-01', 'HUMEDAD_SUELO', '2026-09-15', 1);
INSERT INTO sensor (codigo, tipo, fecha_instalacion, parcela_id) VALUES ('TA-01', 'TEMPERATURA', '2026-09-15', 1);
INSERT INTO sensor (codigo, tipo, fecha_instalacion, parcela_id) VALUES ('HS-02', 'HUMEDAD_SUELO', '2026-09-20', 3);
INSERT INTO sensor (codigo, tipo, fecha_instalacion, parcela_id) VALUES ('CE-01', 'CONDUCTIVIDAD', '2026-09-20', 3);

INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id) VALUES ('ACEITUNA', 18500.00, '2025-11-18', 'EXTRA', 1);
INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id) VALUES ('ACEITUNA', 9200.00, '2025-12-05', 'PRIMERA', 1);
INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id) VALUES ('NARANJA', 12400.00, '2026-01-22', 'PRIMERA', 3);
INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id) VALUES ('LIMON', 6300.00, '2026-02-10', 'SEGUNDA', 3);
INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id) VALUES ('TOMATE', 4100.00, '2026-04-03', 'EXTRA', 5);
INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id) VALUES ('PIMIENTO', 3650.00, '2026-05-14', 'PRIMERA', 5);
INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id) VALUES ('ALMENDRA', 2850.00, '2026-08-27', 'EXTRA', 2);
INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id) VALUES ('UVA', 7800.00, '2026-09-08', 'PRIMERA', 6);
INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id) VALUES ('PISTACHO', 1950.00, '2026-09-21', 'EXTRA', 4);
INSERT INTO produccion (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id) VALUES ('ALMENDRA', 185000.02, '2026-09-30', 'SEGUNDA', 2);

INSERT INTO lectura (sensor_id, fecha_hora, valor)
SELECT
    s.id,
    TIMESTAMPADD(HOUR, n.num, '2026-10-01 00:00:00'),
    ROUND(
        CASE s.tipo
            WHEN 'TEMPERATURA' THEN
                CASE
                    WHEN n.num IN (50, 210) THEN 85.0
                    WHEN n.num = 130 THEN -15.0
                    ELSE 16.5 + 7.5 * SIN(2 * PI() * (MOD(n.num, 24) - 6) / 24) + (RAND() - 0.5) * 2.4
                END
            WHEN 'HUMEDAD_SUELO' THEN
                CASE
                    WHEN n.num IN (50, 210) THEN 98.5
                    WHEN n.num = 130 THEN 2.0
                    ELSE 32.5 - 5.0 * SIN(2 * PI() * (MOD(n.num, 24) - 6) / 24) + (RAND() - 0.5) * 3.0
                END
            ELSE
                CASE
                    WHEN n.num IN (50, 210) THEN 8.5
                    WHEN n.num = 130 THEN 0.05
                    ELSE 1.25 + 0.2 * SIN(2 * PI() * (MOD(n.num, 24) - 6) / 24) + (RAND() - 0.5) * 0.2
                END
        END, 2)
FROM (
    SELECT u.x + d.x * 10 + c.x * 100 AS num
    FROM (SELECT 0 AS x UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4
          UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9) u
    CROSS JOIN (SELECT 0 AS x UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4
                UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9) d
    CROSS JOIN (SELECT 0 AS x UNION ALL SELECT 1 UNION ALL SELECT 2 UNION ALL SELECT 3 UNION ALL SELECT 4
                UNION ALL SELECT 5 UNION ALL SELECT 6 UNION ALL SELECT 7 UNION ALL SELECT 8 UNION ALL SELECT 9) c
) n
CROSS JOIN sensor s
WHERE n.num < 250;