অবশ্যই\! 😊 আমি তোমার এই OpenGL C++ কোডটি একদম সহজ ভাষায়, সুন্দরভাবে এবং Function অনুযায়ী ব্যাখ্যা করছি। যাতে তুমি বুঝতে পারো এবং পরীক্ষায় বা ভাইভায় (Viva) সুন্দরভাবে বলতে পারো।

# 1. এই প্রোগ্রামটি কী করে?

এই প্রোগ্রামটি OpenGL এবং GLUT ব্যবহার করে একটি 3D Cube (ঘনক) তৈরি করে।

- Cube-এর ৬টি Face বা পৃষ্ঠে ৬টি আলাদা রং দেওয়া হয়েছে।
- Cube-টি X, Y এবং Z — তিনটি Axis বরাবর ঘুরতে থাকে।
- Black Background ব্যবহার করা হয়েছে।
- Timer Function-এর সাহায্যে Cube-টি Automatic Rotate করে।

Th30z (Matteo Bertozzi Code): OpenGL: 3D Cube, Rotation, Translation and Texts

[th30z.blogspot.com](<https://th30z.blogspot.com/2009/07/opengl-3d-cube-rotation-translation-and_707.html?utm_source=chatgpt.com>)

# 2. Header File এবং Global Variables

cpp

```cpp
#include <GL/glut.h>

float x = 0, y = 0, z = 0;
```

ব্যাখ্যা:

- `#include <GL/glut.h>`: OpenGL এবং GLUT-এর প্রয়োজনীয় Function ব্যবহার করার জন্য Header File যুক্ত করা হয়েছে।
- `float x = 0`: X-axis বরাবর Rotation Angle সংরক্ষণ করে।
- `float y = 0`: Y-axis বরাবর Rotation Angle সংরক্ষণ করে।
- `float z = 0`: Z-axis বরাবর Rotation Angle সংরক্ষণ করে।

এখানে তিনটি Variable-এর Initial Value হলো 0 degree।

# 3. display() Function

এই Function-এর কাজ হলো Cube তৈরি করা, রং দেওয়া এবং Screen-এ প্রদর্শন করা।

cpp

```cpp
void display()
{
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
    glLoadIdentity();
```

ব্যাখ্যা:

- `glClear()`: আগের Frame-এর Screen পরিষ্কার করে।
- `GL_COLOR_BUFFER_BIT`: Color Buffer পরিষ্কার করে।
- `GL_DEPTH_BUFFER_BIT`: Depth Buffer পরিষ্কার করে।
- `glLoadIdentity()`: আগের Transformation বাদ দিয়ে নতুন Identity Matrix সেট করে।

### Camera Position এবং Cube Rotation

cpp

```cpp
glTranslatef(0, 0, -5);

glRotatef(x, 1, 0, 0);
glRotatef(y, 0, 1, 0);
glRotatef(z, 0, 0, 1);
```

ব্যাখ্যা:

- `glTranslatef(0, 0, -5)`: Cube-কে Z-axis বরাবর 5 unit পিছনে সরিয়ে দেয়, যাতে Cube দেখা যায়।
- `glRotatef(x, 1, 0, 0)`: X-axis বরাবর Cube Rotate করে।
- `glRotatef(y, 0, 1, 0)`: Y-axis বরাবর Cube Rotate করে।
- `glRotatef(z, 0, 0, 1)`: Z-axis বরাবর Cube Rotate করে।

এখানে `glRotatef(angle, x, y, z)`-এর:

- প্রথম Parameter = কত Degree ঘুরবে।
- দ্বিতীয় Parameter = X-axis।
- তৃতীয় Parameter = Y-axis।
- চতুর্থ Parameter = Z-axis।

# 4. Cube তৈরি করার অংশ

cpp

```cpp
glBegin(GL_QUADS);
```

এটি Quad Drawing শুরু করে।

`GL_QUADS` ব্যবহার করে প্রতিটি Face-এর জন্য ৪টি Vertex বা Corner নির্ধারণ করা হয়।

একটি Cube-এর মোট ৬টি Face থাকে।

## ৬টি Face-এর ব্যাখ্যা

### 1. Front Face (সামনের পৃষ্ঠ)

cpp

```cpp
glColor3f(1, 0, 0);

glVertex3f(-1, -1, 1);
glVertex3f( 1, -1, 1);
glVertex3f( 1,  1, 1);
glVertex3f(-1,  1, 1);
```

- `glColor3f(1, 0, 0)` = Red Color।
- `glVertex3f()` দিয়ে প্রতিটি Corner-এর X, Y, Z Coordinate দেওয়া হয়।
- এখানে সামনের পৃষ্ঠের ৪টি Corner তৈরি করা হয়েছে।

### 2. Back Face (পেছনের পৃষ্ঠ)

cpp

```cpp
glColor3f(0, 1, 0);

glVertex3f(-1, -1, -1);
glVertex3f(-1,  1, -1);
glVertex3f( 1,  1, -1);
glVertex3f( 1, -1, -1);
```

- `glColor3f(0, 1, 0)` = Green Color।
- এটি Cube-এর পেছনের পৃষ্ঠ তৈরি করে।

### 3. Top Face (উপরের পৃষ্ঠ)

cpp

```cpp
glColor3f(0, 0, 1);

glVertex3f(-1, 1, -1);
glVertex3f(-1, 1,  1);
glVertex3f( 1, 1,  1);
glVertex3f( 1, 1, -1);
```

- `glColor3f(0, 0, 1)` = Blue Color।
- এটি Cube-এর উপরের পৃষ্ঠ তৈরি করে।

### 4. Bottom Face (নিচের পৃষ্ঠ)

cpp

```cpp
glColor3f(1, 1, 0);

glVertex3f(-1, -1, -1);
glVertex3f( 1, -1, -1);
glVertex3f( 1, -1,  1);
glVertex3f(-1, -1,  1);
```

- `glColor3f(1, 1, 0)` = Yellow Color।
- এটি Cube-এর নিচের পৃষ্ঠ তৈরি করে।

### 5. Right Face (ডান পাশের পৃষ্ঠ)

cpp

```cpp
glColor3f(1, 0, 1);

glVertex3f(1, -1, -1);
glVertex3f(1,  1, -1);
glVertex3f(1,  1,  1);
glVertex3f(1, -1,  1);
```

- `glColor3f(1, 0, 1)` = Magenta Color।
- এটি Cube-এর ডান পাশের পৃষ্ঠ তৈরি করে।

### 6. Left Face (বাম পাশের পৃষ্ঠ)

cpp

```cpp
glColor3f(0, 1, 1);

glVertex3f(-1, -1, -1);
glVertex3f(-1, -1,  1);
glVertex3f(-1,  1,  1);
glVertex3f(-1,  1, -1);
```

- `glColor3f(0, 1, 1)` = Cyan Color।
- এটি Cube-এর বাম পাশের পৃষ্ঠ তৈরি করে।

### Color Summary

| Face | Color | RGB Value |
| --- | --- | --- |
| Front | Red | (1,0,0) |
| Back | Green | (0,1,0) |
| Top | Blue | (0,0,1) |
| Bottom | Yellow | (1,1,0) |
| Right | Magenta | (1,0,1) |
| Left | Cyan | (0,1,1) |

cpp

```cpp
glEnd();
glutSwapBuffers();
```

- `glEnd()`: Quad Drawing শেষ করে।
- `glutSwapBuffers()`: Double Buffering ব্যবহার করে সম্পূর্ণ তৈরি হওয়া Frame Screen-এ প্রদর্শন করে।

# 5. update() Function

এই Function-এর কাজ হলো Cube-কে Automatic Rotate করানো।

cpp

```cpp
void update(int value)
{
    x += 1;
    y += 1;
    z += 1;

    glutPostRedisplay();

    glutTimerFunc(16, update, 0);
}
```

লাইন বাই লাইন ব্যাখ্যা:

1. `void update(int value)`: Timer Callback Function।
2. `x += 1`: X-axis Rotation Angle 1 degree বাড়ায়।
3. `y += 1`: Y-axis Rotation Angle 1 degree বাড়ায়।
4. `z += 1`: Z-axis Rotation Angle 1 degree বাড়ায়।
5. `glutPostRedisplay()`: Screen আবার Redraw করার নির্দেশ দেয়।
6. `glutTimerFunc(16, update, 0)`: 16 milliseconds পর আবার update Function Call করে।

অর্থাৎ Cube প্রতি Timer Callback-এ তিনটি Axis বরাবর 1 degree করে Rotate করে।

# 6. init() Function

এই Function-এর কাজ হলো OpenGL-এর প্রাথমিক Settings Configure করা।

cpp

```cpp
void init()
{
    glEnable(GL_DEPTH_TEST);

    glClearColor(0, 0, 0, 1);

    glMatrixMode(GL_PROJECTION);

    gluPerspective(45, 1, 1, 100);

    glMatrixMode(GL_MODELVIEW);
}
```

ব্যাখ্যা:

- `glEnable(GL_DEPTH_TEST)`: Depth Testing চালু করে। এর ফলে Cube-এর সামনের অংশ পেছনের অংশকে সঠিকভাবে ঢেকে রাখে।
- `glClearColor(0, 0, 0, 1)`: Background Color Black সেট করে।
- `glMatrixMode(GL_PROJECTION)`: Projection Matrix Select করে।
- `gluPerspective(45, 1, 1, 100)`: Perspective Projection তৈরি করে।
  - `45` = Field of View Angle।
  - `1` = Aspect Ratio।
  - `1` = Near Clipping Plane।
  - `100` = Far Clipping Plane।
- `glMatrixMode(GL_MODELVIEW)`: Model View Matrix Select করে।

# 7. main() Function

এটি প্রোগ্রামের Main Function। এখান থেকে পুরো প্রোগ্রাম চালু হয়।

cpp

```cpp
int main(int argc, char** argv)
{
    glutInit(&argc, argv);

    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH);

    glutInitWindowSize(600, 600);

    glutCreateWindow("3D Cube Rotation");

    init();

    glutDisplayFunc(display);

    glutTimerFunc(16, update, 0);

    glutMainLoop();

    return 0;
}
```

লাইন বাই লাইন ব্যাখ্যা:

1. `glutInit(&argc, argv)`: GLUT Library Initialize করে।
2. `glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH)`: Display Mode সেট করে।
   - `GLUT_DOUBLE` = Double Buffering।
   - `GLUT_RGB` = RGB Color Mode।
   - `GLUT_DEPTH` = Depth Buffer Enable।
3. `glutInitWindowSize(600, 600)`: Window-এর Width এবং Height 600 × 600 Pixel সেট করে।
4. `glutCreateWindow("3D Cube Rotation")`: 3D Cube Rotation নামে Window তৈরি করে।
5. `init()`: OpenGL-এর Initial Settings Configure করে।
6. `glutDisplayFunc(display)`: Display Callback হিসেবে display() Function Register করে।
7. `glutTimerFunc(16, update, 0)`: 16 milliseconds পর update() Function Call করে।
8. `glutMainLoop()`: GLUT Event Loop চালু রাখে। এর মাধ্যমে Window এবং Callback Function কাজ করতে থাকে।
9. `return 0`: প্রোগ্রাম সফলভাবে শেষ হলে 0 Return করে।

# 8. Function Summary (পরীক্ষার জন্য গুরুত্বপূর্ণ)

| Function | কাজ |
| --- | --- |
| `main()` | Program শুরু করে |
| `init()` | OpenGL Settings Initialize করে |
| `display()` | 3D Cube Draw করে |
| `update()` | Cube Rotate করে |
| `glutMainLoop()` | Program-এর Event Loop চালায় |

# 9. Viva Questions and Answers

Q1. What is OpenGL?

Ans: OpenGL is a graphics library used to create 2D and 3D graphics.

Q2. What is GLUT?

Ans: GLUT stands for OpenGL Utility Toolkit. It helps create windows and handle user interaction.

Q3. What is GL\_QUADS?

Ans: GL\_QUADS is used to draw quadrilateral shapes using four vertices.

Q4. Why do we use glEnable(GL\_DEPTH\_TEST)?

Ans: To determine which object or surface is in front and which is behind.

Q5. What is glRotatef()?

Ans: It is used to rotate an object around a specified axis.

Q6. What is glTranslatef()?

Ans: It is used to move an object from one position to another.

Q7. What is glColor3f()?

Ans: It is used to set the RGB color of an object.

Q8. Why do we use glutSwapBuffers()?

Ans: It displays the completed frame using Double Buffering.

Q9. What is gluPerspective()?

Ans: It creates a perspective projection to display 3D objects.

Q10. Why is glutTimerFunc(16, update, 0) used?

Ans: It calls the update function repeatedly after every 16 milliseconds.

# 10. পুরো প্রোগ্রামের Working Process

main() Function

Program শুরু হয়

init() Function

OpenGL Settings Configure করে

display() Function

৬টি রঙিন Face দিয়ে Cube তৈরি করে

update() Function

X, Y, Z Axis-এ Rotation Angle বাড়ায়

glutPostRedisplay()

Screen আবার Draw করে

Timer-এর মাধ্যমে Process চলতে থাকে

## পরীক্ষায় লেখার জন্য সংক্ষিপ্ত Description

English:

This program creates a 3D rotating cube using OpenGL and GLUT. The cube consists of six faces, and each face has a different color. The `display()` function draws the cube, the `init()` function initializes OpenGL settings, and the `update()` function changes the rotation angles along the X, Y, and Z axes. The `glutTimerFunc()` function repeatedly calls the update function to create continuous rotation. Thus, the program displays a continuously rotating colorful 3D cube.

একটি গুরুত্বপূর্ণ বিষয়: তোমার কোডটি Legacy OpenGL (Fixed Function Pipeline) ব্যবহার করে। আধুনিক OpenGL-এ `GL_QUADS` সরাসরি ব্যবহার করা যায় না; সেখানে সাধারণত Triangles ব্যবহার করা হয়।

এভাবে Function ধরে বুঝলে পুরো কোডটি মনে রাখা এবং Viva-তে ব্যাখ্যা করা অনেক সহজ হবে। 😊