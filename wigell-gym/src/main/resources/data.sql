
INSERT INTO trainer (id, name, specialty) VALUES (1, 'Mohamed Sharshar', 'Strength');
INSERT INTO trainer (id, name, specialty) VALUES (2, 'Sara Elhady', 'Yoga');
INSERT INTO trainer (id, name, specialty) VALUES (3, 'Omar Tarek', 'Cardio');

INSERT INTO workout (id, name, type, max_participants, price_sek, trainer_id) VALUES
                                                                                  (1, 'Morning Yoga', 'yoga', 12, 150, 2),
                                                                                  (2, 'Power Strength', 'strength', 8, 220, 1),
                                                                                  (3, 'HIIT Blast', 'cardio', 10, 180, 3);


INSERT INTO booking (id, customer_name, date, status, workout_id, total_price_sek)
VALUES (1, 'mohamed', DATE_ADD(CURDATE(), INTERVAL 5 DAY), 'CREATED', 1, 150);
INSERT INTO booking (id, customer_name, date, status, workout_id, total_price_sek)
VALUES (2, 'hassan',  DATE_SUB(CURDATE(), INTERVAL 10 DAY), 'CREATED', 3, 180);
