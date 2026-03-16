import os
import json
import csv

#employees = [{
#    "name":"Spongebob",
#    "age": 30,
#    "job":"cook"
#},
#{
#    "name": "Patrick",
#    "age":35,
#    "job":"none"   
#}]

employees = [["Name","Age", "Job"],
             ["Spongebob",30, "Cook"],
             ["Patrick", 37,"unempployed"],
             ["Sandy", 27, "Scientist"]]
file_path = "Files/stuff/test.txt"

try:
    with open(file_path,"w", newline="") as file:
        #for employee in employees:
        #    json.dump(employee, file, indent=4)
        #    print(f"The employee {employee} has been added to the File!")
        writer = csv.writer(file)
        for row in employees:
            writer.writerow(row)
        print(f"csv file has been created!")
            
except FileExistsError:
    print("That file already exists!")