import datetime

date = datetime.date(2026,3,15)
today = datetime.date.today()

now = datetime.datetime.now()

now = now.strftime("Time: %H:%M:%S \nDate: %d-%m-%y")

target_datetime = datetime.datetime(2030,1,2,12,30,1)
current_datetime = datetime.datetime.now()

if target_datetime < current_datetime:
    print("Target date has passed")
else:
    print("Target date has not passed")
    
print(now)