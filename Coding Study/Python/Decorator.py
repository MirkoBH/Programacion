

def add_sprinkles(func):
    def wrappper(*args, **kwargs):
        print("Adding Sprinkles...")
        func(*args, **kwargs)
    return wrappper

def add_fudge(func):
    def wrapper(*args, **kwargs):
        print("Adding Fudge...")
        func(*args, **kwargs)
    return wrapper


@add_sprinkles
@add_fudge

def get_ice_cream(flavor):
    print(f"Here is your {flavor} Ice Cream")

get_ice_cream("Vanilla")    
