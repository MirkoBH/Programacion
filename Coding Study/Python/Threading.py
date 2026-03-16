import threading
import time


def walk_dog(first, last):
    time.sleep(8)
    print(f"you finish walking {first} {last}")
    
def take_out_trash():
    time.sleep(2)
    print("you took out the trash")
    
def get_mail():
    time.sleep(4)
    print("You got your Mail")
    

chore1 = threading.Thread(target=walk_dog, args=("Scooby","Doo"))
chore1.start()

chore2 = threading.Thread(target=take_out_trash)
chore2.start()

chore3 = threading.Thread(target=get_mail)
chore3.start()

chore1.join()
chore2.join()
chore3.join()

print("All chore are complete!")