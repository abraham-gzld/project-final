INSERT INTO departament (`name`)
SELECT initial_data.departament_name
FROM (
    SELECT 'Desarrollo' AS departament_name
    UNION ALL SELECT 'Recursos Humanos'
    UNION ALL SELECT 'Finanzas'
) AS initial_data
LEFT JOIN departament existing
    ON existing.`name` = initial_data.departament_name
WHERE existing.departament_id IS NULL;

INSERT INTO project (project_name, departament_id)
SELECT initial_data.project_name, d.departament_id
FROM (
    SELECT 'Portal de empleados' AS project_name, 'Desarrollo' AS departament_name
    UNION ALL SELECT 'Proceso de selección', 'Recursos Humanos'
) AS initial_data
JOIN departament d
    ON d.`name` = initial_data.departament_name
LEFT JOIN project existing
    ON existing.project_name = initial_data.project_name
   AND existing.departament_id = d.departament_id
WHERE existing.project_id IS NULL;

INSERT INTO employee (`name`, email, `password`, phone, departament_id)
SELECT initial_data.employee_name,
       initial_data.email,
       initial_data.employee_password,
       initial_data.phone,
       d.departament_id
FROM (
    SELECT 'Ana García' AS employee_name,
           'ana.garcia@example.com' AS email,
           'Demo123!' AS employee_password,
           '5551001' AS phone,
           'Desarrollo' AS departament_name
    UNION ALL SELECT 'Luis Pérez',
           'luis.perez@example.com',
           'Demo123!',
           '5551002',
           'Recursos Humanos'
    UNION ALL SELECT 'María López',
           'maria.lopez@example.com',
           'Demo123!',
           '5551003',
           'Finanzas'
) AS initial_data
JOIN departament d
    ON d.`name` = initial_data.departament_name
LEFT JOIN employee existing
    ON existing.email = initial_data.email
WHERE existing.employee_id IS NULL;
