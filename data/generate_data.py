import random
import csv

with open("predict_large.csv", "w", newline="") as file:
    writer = csv.writer(file)

    # Header
    writer.writerow(["studentId", "attendance", "grade", "testScore"])

    for i in range(1, 501):
        student_id = f"S{i:03d}"

        attendance = random.randint(30, 100)
        grade = random.randint(30, 100)
        test_score = random.randint(30, 100)

        writer.writerow([student_id, attendance, grade, test_score])

print("CSV file with 500 rows generated!")