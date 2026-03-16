
import math


class Shape:
    def __init__(self, color, isFilled):
        self.color = color
        self.isFilled = isFilled
        
    def describe(self):
        print(f"Color is: {self.color} \nAnd is {'filled' if self.isFilled else 'not filled'}")
        
        

class Circle(Shape):
    def __init__(self, color, isFilled, radius):
        super().__init__(color, isFilled)
        self.radius = radius
    
    def describe(self):
        print(f"The circle has an area of {math.pi * pow(self.radius,2):.2f} cm^2")
        super().describe()
        
class Square(Shape):
    def __init__(self, color, isFilled, width):
        super().__init__(color, isFilled)
        self.width = width
    def describe(self):
        print(f"The Square has an Area of {pow(self.width,2):.2f} cm^2")
        super().describe()
        
class Triangle(Shape):
    def __init__(self, color, isFilled, width, height):
        super().__init__(color, isFilled)
        self.width = width
        self.height = height
    def describe(self):
        print(f"The Triangle has an area of {self.width * self.height:.2f} cm^2",.2)
        super().describe()
        

circle = Circle("Red", True, 3)

circle.describe()