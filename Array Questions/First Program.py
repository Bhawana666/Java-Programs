import turtle

t = turtle.Turtle()

# House body
for i in range(4):
    t.forward(100)
    t.left(90)

# Roof
t.left(45)
t.forward(70)
t.left(90)
t.forward(70)

# Door
t.penup()
t.goto(40,0)
t.pendown()

for i in range(2):
    t.left(45)
    t.forward(40)
    t.left(90)
    t.forward(20)

turtle.done()