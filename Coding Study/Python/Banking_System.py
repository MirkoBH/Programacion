#Banking System

def show_balance():
    print(f"Your balance is: ${balance:.2f}")

def deposite():
    amount = float(input("Enter the amount you are depositing: "))
    if amount > 0:
        return amount
    else:
        print("That is not a valid amount.")
        return 0
        
def withdraw():
    amount = float(input("Enter the amount you are withdroawing: "))
    if amount > 0 and amount <= balance:
        return amount
    else:
        print("That is not a valid amount.")
        return 0

balance = 0
is_running = True

while is_running:
    print("Banking Program")
    print("1. Show Balance")
    print("2. Deposit")
    print("3. Withdraw")
    print("4. Exit")
    
    choice = int(input("Select the option (1-4): "))
    
    match choice:
        case 1:
            show_balance()
        case 2:
           balance += deposite()
        case 3:
            balance -= withdraw()
        case 4:
            is_running = False
        case _:
            print("That is not a valid choice.")
            
        
    