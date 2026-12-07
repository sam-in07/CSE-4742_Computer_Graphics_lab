House Static Shape

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    // House body
    setcolor(WHITE);
    rectangle(150, 200, 400, 400);

    // Roof
    line(150, 200, 275, 100);
    line(275, 100, 400, 200);
    line(150, 200, 400, 200);

    // Door
    rectangle(250, 300, 310, 400);
    circle(300, 350, 3);

    // Windows
    rectangle(175, 230, 230, 280);
    rectangle(330, 230, 385, 280);

    line(202, 230, 202, 280);
    line(175, 255, 230, 255);

    line(357, 230, 357, 280);
    line(330, 255, 385, 255);

    getch();
    closegraph();
    return 0;
}

Static Car:

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    // Car body
    rectangle(120, 250, 450, 350);

    // Car roof
    line(180, 250, 240, 170);
    line(240, 170, 350, 170);
    line(350, 170, 410, 250);

    // Windows
    line(245, 180, 245, 245);
    line(345, 180, 345, 245);
    line(245, 180, 345, 180);

    // Wheels
    setfillstyle(SOLID_FILL, DARKGRAY);
    fillellipse(200, 350, 35, 35);
    fillellipse(380, 350, 35, 35);

    // Wheel centers
    setfillstyle(SOLID_FILL, WHITE);
    fillellipse(200, 350, 12, 12);
    fillellipse(380, 350, 12, 12);

    // Headlight
    circle(435, 290, 12);

    getch();
    closegraph();
    return 0;
}

Static Tv

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    // TV outer body
    rectangle(100, 120, 450, 350);

    // TV screen
    rectangle(125, 145, 350, 325);

    // Control panel
    rectangle(370, 150, 430, 320);

    // Buttons
    circle(400, 190, 12);
    circle(400, 235, 12);
    circle(400, 280, 12);

    // TV antenna
    line(230, 120, 180, 65);
    line(230, 120, 280, 65);

    // TV stand
    line(220, 350, 200, 390);
    line(330, 350, 350, 390);
    line(200, 390, 350, 390);

    getch();
    closegraph();
    return 0;
}

Static emoji

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    // Face
    setcolor(YELLOW);
    setfillstyle(SOLID_FILL, YELLOW);
    fillellipse(300, 220, 120, 120);

    // Eyes
    setcolor(BLACK);
    setfillstyle(SOLID_FILL, BLACK);
    fillellipse(260, 180, 12, 18);
    fillellipse(340, 180, 12, 18);

    // Smile
    arc(300, 220, 200, 340, 65);

    getch();
    closegraph();
    return 0;
}

Static ID Card:

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    // Card body
    rectangle(120, 100, 460, 350);

    // Profile picture area
    rectangle(150, 140, 270, 300);

    // Head
    circle(210, 195, 30);

    // Body
    arc(210, 285, 0, 180, 55);

    // Information lines
    line(300, 170, 420, 170);
    line(300, 210, 420, 210);
    line(300, 250, 420, 250);
    line(300, 290, 390, 290);

    // Card title
    outtextxy(150, 115, "ID CARD");

    getch();
    closegraph();
    return 0;
}

Moving BUS:

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;

    int x = 100, y = 150;
    int step = 15;
    char ch;

    initgraph(&gd, &gm, "");

    while (1)
    {
        cleardevice();

        // Bus body
        rectangle(x, y, x+300, y+120);

        // Front windshield
        rectangle(x+220, y+15, x+285, y+65);

        // Windows
        rectangle(x+20, y+15, x+80, y+65);
        rectangle(x+90, y+15, x+150, y+65);
        rectangle(x+160, y+15, x+210, y+65);

        // Wheels
        circle(x+65, y+120, 25);
        circle(x+240, y+120, 25);

        // Wheel centers
        circle(x+65, y+120, 10);
        circle(x+240, y+120, 10);

        // Instructions
        outtextxy(10, 10, "L=Left R=Right U=Up D=Down ESC=Exit");

        ch = getch();

        if (ch == 'l' || ch == 'L')
            x -= step;
        else if (ch == 'r' || ch == 'R')
            x += step;
        else if (ch == 'u' || ch == 'U')
            y -= step;
        else if (ch == 'd' || ch == 'D')
            y += step;
        else if (ch == 27)
            break;

        // Boundary checking
        if (x < 0) x = 0;
        if (x > getmaxx()-300) x = getmaxx()-300;
        if (y < 30) y = 30;
        if (y > getmaxy()-150) y = getmaxy()-150;
    }

    closegraph();
    return 0;
}

Moving bird

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;

    int x = 200, y = 200;
    int step = 15;
    char ch;

    initgraph(&gd, &gm, "");

    while (1)
    {
        cleardevice();

        // Bird body
        ellipse(x, y, 0, 360, 60, 35);

        // Head
        circle(x+55, y-25, 25);

        // Eye
        circle(x+65, y-30, 4);

        // Beak
        line(x+80, y-25, x+105, y-15);
        line(x+105, y-15, x+80, y-10);

        // Wing
        line(x-20, y-5, x+10, y-40);
        line(x+10, y-40, x+35, y-5);
        line(x+35, y-5, x-20, y-5);

        // Tail
        line(x-55, y, x-85, y-25);
        line(x-55, y, x-85, y+25);

        // Instructions
        outtextxy(10, 10, "L=Left R=Right U=Up D=Down ESC=Exit");

        ch = getch();

        if (ch == 'l' || ch == 'L')
            x -= step;
        else if (ch == 'r' || ch == 'R')
            x += step;
        else if (ch == 'u' || ch == 'U')
            y -= step;
        else if (ch == 'd' || ch == 'D')
            y += step;
        else if (ch == 27)
            break;

        // Boundary checking
        if (x < 90) x = 90;
        if (x > getmaxx()-110) x = getmaxx()-110;
        if (y < 70) y = 70;
        if (y > getmaxy()-70) y = getmaxy()-70;
    }

    closegraph();
    return 0;
}

Moving Human

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;

    int x = 250, y = 150;
    int step = 15;
    char ch;

    initgraph(&gd, &gm, "");

    while (1)
    {
        cleardevice();

        // Head
        circle(x, y, 25);

        // Body
        line(x, y+25, x, y+110);

        // Hands
        line(x, y+45, x-40, y+80);
        line(x, y+45, x+40, y+80);

        // Legs
        line(x, y+110, x-35, y+165);
        line(x, y+110, x+35, y+165);

        // Instructions
        outtextxy(10, 10, "L=Left R=Right U=Up D=Down ESC=Exit");

        ch = getch();

        if (ch == 'l' || ch == 'L')
            x -= step;
        else if (ch == 'r' || ch == 'R')
            x += step;
        else if (ch == 'u' || ch == 'U')
            y -= step;
        else if (ch == 'd' || ch == 'D')
            y += step;
        else if (ch == 27)
            break;

        // Boundary checking
        if (x < 40) x = 40;
        if (x > getmaxx()-40) x = getmaxx()-40;
        if (y < 40) y = 40;
        if (y > getmaxy()-170) y = getmaxy()-170;
    }

    closegraph();
    return 0;
}


Glut Codes
3d cube rotating 

#include <GL/glut.h>

float angle = 0;

void display()
{
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

    glMatrixMode(GL_MODELVIEW);
    glLoadIdentity();

    glTranslatef(0, 0, -6);

    // Rotate cube
    glRotatef(angle, 1, 1, 0);

    // Draw cube
    glColor3f(0, 1, 0);
    glutSolidCube(2);

    glutSwapBuffers();
}

void update(int value)
{
    angle += 2;

    if (angle >= 360)
        angle = 0;

    glutPostRedisplay();

    // Call update again after 16 milliseconds
    glutTimerFunc(16, update, 0);
}

void reshape(int w, int h)
{
    if (h == 0) h = 1;

    glViewport(0, 0, w, h);

    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();

    gluPerspective(45, (float)w/h, 1, 100);

    glMatrixMode(GL_MODELVIEW);
}

int main(int argc, char** argv)
{
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH);

    glutInitWindowSize(600, 500);
    glutCreateWindow("Rotating 3D Cube");

    glEnable(GL_DEPTH_TEST);

    glutDisplayFunc(display);
    glutReshapeFunc(reshape);

    // Start animation
    glutTimerFunc(16, update, 0);

    glutMainLoop();

    return 0;
}

Rotating sphere

#include <GL/glut.h>

float angle = 0;

void display()
{
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

    glMatrixMode(GL_MODELVIEW);
    glLoadIdentity();

    glTranslatef(0, 0, -6);

    glRotatef(angle, 1, 1, 0);

    glColor3f(0, 1, 0);

    // Draw sphere
    glutSolidSphere(1.5, 40, 40);

    glutSwapBuffers();
}

void update(int value)
{
    angle += 2;

    if (angle >= 360)
        angle = 0;

    glutPostRedisplay();
    glutTimerFunc(16, update, 0);
}

void reshape(int w, int h)
{
    if (h == 0) h = 1;

    glViewport(0, 0, w, h);

    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();

    gluPerspective(45, (float)w/h, 1, 100);

    glMatrixMode(GL_MODELVIEW);
}

int main(int argc, char** argv)
{
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH);

    glutInitWindowSize(600, 500);
    glutCreateWindow("Rotating Sphere");

    glEnable(GL_DEPTH_TEST);

    glEnable(GL_LIGHTING);
    glEnable(GL_LIGHT0);

    GLfloat light[] = {4, 5, 5, 1};
    glLightfv(GL_LIGHT0, GL_POSITION, light);

    glEnable(GL_COLOR_MATERIAL);
    glColorMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE);

    glutDisplayFunc(display);
    glutReshapeFunc(reshape);

    glutTimerFunc(16, update, 0);

    glutMainLoop();

    return 0;
}

Rotating cone

#include <GL/glut.h>

float angle = 0;

void display()
{
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

    glMatrixMode(GL_MODELVIEW);
    glLoadIdentity();

    glTranslatef(0, 0, -7);

    glRotatef(angle, 1, 1, 0);

    glColor3f(0, 0, 1);

    // Draw cone
    glutSolidCone(1.5, 3, 40, 40);

    glutSwapBuffers();
}

void update(int value)
{
    angle += 2;

    if (angle >= 360)
        angle = 0;

    glutPostRedisplay();
    glutTimerFunc(16, update, 0);
}

void reshape(int w, int h)
{
    if (h == 0) h = 1;

    glViewport(0, 0, w, h);

    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();

    gluPerspective(45, (float)w/h, 1, 100);

    glMatrixMode(GL_MODELVIEW);
}

int main(int argc, char** argv)
{
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH);

    glutInitWindowSize(600, 500);
    glutCreateWindow("Rotating Cone");

    glEnable(GL_DEPTH_TEST);

    glEnable(GL_LIGHTING);
    glEnable(GL_LIGHT0);

    GLfloat light[] = {4, 5, 5, 1};
    glLightfv(GL_LIGHT0, GL_POSITION, light);

    glEnable(GL_COLOR_MATERIAL);
    glColorMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE);

    glutDisplayFunc(display);
    glutReshapeFunc(reshape);

    glutTimerFunc(16, update, 0);

    glutMainLoop();

    return 0;
}

Rotating torus 

#include <GL/glut.h>

float angle = 0;

void display()
{
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

    glMatrixMode(GL_MODELVIEW);
    glLoadIdentity();

    glTranslatef(0, 0, -7);

    glRotatef(angle, 1, 1, 0);

    glColor3f(1, 0, 0);

    // Draw torus
    glutSolidTorus(0.4, 1.5, 40, 40);

    glutSwapBuffers();
}

void update(int value)
{
    angle += 2;

    if (angle >= 360)
        angle = 0;

    glutPostRedisplay();
    glutTimerFunc(16, update, 0);
}

void reshape(int w, int h)
{
    if (h == 0) h = 1;

    glViewport(0, 0, w, h);

    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();

    gluPerspective(45, (float)w/h, 1, 100);

    glMatrixMode(GL_MODELVIEW);
}

int main(int argc, char** argv)
{
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH);

    glutInitWindowSize(600, 500);
    glutCreateWindow("Rotating Torus");

    glEnable(GL_DEPTH_TEST);

    glEnable(GL_LIGHTING);
    glEnable(GL_LIGHT0);

    GLfloat light[] = {4, 5, 5, 1};
    glLightfv(GL_LIGHT0, GL_POSITION, light);

    glEnable(GL_COLOR_MATERIAL);
    glColorMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE);

    glutDisplayFunc(display);
    glutReshapeFunc(reshape);

    glutTimerFunc(16, update, 0);

    glutMainLoop();

    return 0;
}

3D cube

#include <GL/glut.h>

void display()
{
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

    glMatrixMode(GL_MODELVIEW);
    glLoadIdentity();

    // Camera position
    gluLookAt(4, 3, 6,  0, 0, 0,  0, 1, 0);

    // Cube color
    glColor3f(0, 1, 0);

    // Draw 3D cube
    glutSolidCube(2.0);

    glutSwapBuffers();
}

void reshape(int w, int h)
{
    if (h == 0) h = 1;

    glViewport(0, 0, w, h);

    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();

    gluPerspective(45, (float)w / h, 1, 100);

    glMatrixMode(GL_MODELVIEW);
}

int main(int argc, char** argv)
{
    glutInit(&argc, argv);

    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH);

    glutInitWindowSize(600, 500);
    glutCreateWindow("3D Cube");

    // Enable depth testing
    glEnable(GL_DEPTH_TEST);

    // Enable lighting
    glEnable(GL_LIGHTING);
    glEnable(GL_LIGHT0);

    GLfloat light[] = {4, 5, 5, 1};
    glLightfv(GL_LIGHT0, GL_POSITION, light);

    glEnable(GL_COLOR_MATERIAL);
    glColorMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE);

    // White background
    glClearColor(1, 1, 1, 1);

    glutDisplayFunc(display);
    glutReshapeFunc(reshape);

    glutMainLoop();

    return 0;
}

3D Sphere

#include <GL/glut.h>

void display()
{
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

    glMatrixMode(GL_MODELVIEW);
    glLoadIdentity();

    gluLookAt(4, 3, 6, 0, 0, 0, 0, 1, 0);

    glColor3f(0, 1, 0);

    glutSolidSphere(1.5, 30, 30);

    glutSwapBuffers();
}

void reshape(int w, int h)
{
    if (h == 0) h = 1;

    glViewport(0, 0, w, h);

    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();

    gluPerspective(45, (float)w / h, 1, 100);

    glMatrixMode(GL_MODELVIEW);
}

int main(int argc, char** argv)
{
    glutInit(&argc, argv);

    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH);
    glutInitWindowSize(600, 500);
    glutCreateWindow("3D Sphere");

    glEnable(GL_DEPTH_TEST);
    glEnable(GL_LIGHTING);
    glEnable(GL_LIGHT0);

    GLfloat light[] = {4, 5, 5, 1};
    glLightfv(GL_LIGHT0, GL_POSITION, light);

    glEnable(GL_COLOR_MATERIAL);
    glColorMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE);

    glClearColor(1, 1, 1, 1);

    glutDisplayFunc(display);
    glutReshapeFunc(reshape);

    glutMainLoop();

    return 0;
}

3D cone

#include <GL/glut.h>

void display()
{
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

    glMatrixMode(GL_MODELVIEW);
    glLoadIdentity();

    gluLookAt(4, 3, 6, 0, 0, 0, 0, 1, 0);

    glColor3f(1, 0, 0);

    glutSolidCone(1.5, 3.0, 30, 30);

    glutSwapBuffers();
}

void reshape(int w, int h)
{
    if (h == 0) h = 1;

    glViewport(0, 0, w, h);

    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();

    gluPerspective(45, (float)w / h, 1, 100);

    glMatrixMode(GL_MODELVIEW);
}

int main(int argc, char** argv)
{
    glutInit(&argc, argv);

    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH);
    glutInitWindowSize(600, 500);
    glutCreateWindow("3D Cone");

    glEnable(GL_DEPTH_TEST);
    glEnable(GL_LIGHTING);
    glEnable(GL_LIGHT0);

    GLfloat light[] = {4, 5, 5, 1};
    glLightfv(GL_LIGHT0, GL_POSITION, light);

    glEnable(GL_COLOR_MATERIAL);
    glColorMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE);

    glClearColor(1, 1, 1, 1);

    glutDisplayFunc(display);
    glutReshapeFunc(reshape);

    glutMainLoop();

    return 0;
}

3d cone

#include <GL/glut.h>

void display()
{
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

    glMatrixMode(GL_MODELVIEW);
    glLoadIdentity();

    gluLookAt(4, 3, 6, 0, 0, 0, 0, 1, 0);

    glColor3f(0, 0, 1);

    glutSolidTorus(0.4, 1.5, 30, 30);

    glutSwapBuffers();
}

void reshape(int w, int h)
{
    if (h == 0) h = 1;

    glViewport(0, 0, w, h);

    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();

    gluPerspective(45, (float)w / h, 1, 100);

    glMatrixMode(GL_MODELVIEW);
}

int main(int argc, char** argv)
{
    glutInit(&argc, argv);

    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH);
    glutInitWindowSize(600, 500);
    glutCreateWindow("3D Torus");

    glEnable(GL_DEPTH_TEST);
    glEnable(GL_LIGHTING);
    glEnable(GL_LIGHT0);

    GLfloat light[] = {4, 5, 5, 1};
    glLightfv(GL_LIGHT0, GL_POSITION, light);

    glEnable(GL_COLOR_MATERIAL);
    glColorMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE);

    glClearColor(1, 1, 1, 1);

    glutDisplayFunc(display);
    glutReshapeFunc(reshape);

    glutMainLoop();

    return 0;
}

3d cylinder

#include <GL/glut.h>

void display()
{
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

    glMatrixMode(GL_MODELVIEW);
    glLoadIdentity();

    gluLookAt(4, 3, 6, 0, 0, 0, 0, 1, 0);

    glColor3f(1, 0.5, 0);

    GLUquadric *q = gluNewQuadric();

    // Draw cylinder
    glPushMatrix();

    glRotatef(-90, 1, 0, 0);

    gluCylinder(q, 1.0, 1.0, 2.5, 30, 30);

    // Bottom cap
    gluDisk(q, 0, 1.0, 30, 1);

    // Top cap
    glTranslatef(0, 0, 2.5);
    gluDisk(q, 0, 1.0, 30, 1);

    glPopMatrix();

    gluDeleteQuadric(q);

    glutSwapBuffers();
}

void reshape(int w, int h)
{
    if (h == 0) h = 1;

    glViewport(0, 0, w, h);

    glMatrixMode(GL_PROJECTION);
    glLoadIdentity();

    gluPerspective(45, (float)w / h, 1, 100);

    glMatrixMode(GL_MODELVIEW);
}

int main(int argc, char** argv)
{
    glutInit(&argc, argv);

    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH);
    glutInitWindowSize(600, 500);
    glutCreateWindow("3D Cylinder");

    glEnable(GL_DEPTH_TEST);
    glEnable(GL_LIGHTING);
    glEnable(GL_LIGHT0);

    GLfloat light[] = {4, 5, 5, 1};
    glLightfv(GL_LIGHT0, GL_POSITION, light);

    glEnable(GL_COLOR_MATERIAL);
    glColorMaterial(GL_FRONT, GL_AMBIENT_AND_DIFFUSE);

    glClearColor(1, 1, 1, 1);

    glutDisplayFunc(display);
    glutReshapeFunc(reshape);

    glutMainLoop();

    return 0;
}


1.Left right up down circle:

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;

    // Initial center position of circle
    int x = 320, y = 240;
    int radius = 30;
    int step = 15;

    char ch;

    initgraph(&gd, &gm, "");

    while (1)
    {
        cleardevice();

        // Draw circle
        circle(x, y, radius);

        // Display instructions
        outtextxy(10, 10, "Press l = Left");
        outtextxy(10, 30, "Press r = Right");
        outtextxy(10, 50, "Press u = Up");
        outtextxy(10, 70, "Press d = Down");
        outtextxy(10, 90, "Press ESC = Exit");

        ch = getch();

        if (ch == 'l' || ch == 'L')
        {
            x = x - step;
        }
        else if (ch == 'r' || ch == 'R')
        {
            x = x + step;
        }
        else if (ch == 'u' || ch == 'U')
        {
            y = y - step;
        }
        else if (ch == 'd' || ch == 'D')
        {
            y = y + step;
        }
        else if (ch == 27)
        {
            break;
        }

        // Prevent circle from moving outside screen
        if (x < radius)
            x = radius;

        if (x > getmaxx() - radius)
            x = getmaxx() - radius;

        if (y < radius)
            y = radius;

        if (y > getmaxy() - radius)
            y = getmaxy() - radius;
    }

    closegraph();
    return 0;
}


2. Moving Square 

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;

    // Initial position of square
    int x = 280, y = 200;
    int size = 80;
    int step = 15;

    char ch;

    initgraph(&gd, &gm, "");

    while (1)
    {
        cleardevice();

        // Draw square
        rectangle(x, y, x + size, y + size);

        // Display instructions
        outtextxy(10, 10, "l = Left");
        outtextxy(10, 30, "r = Right");
        outtextxy(10, 50, "u = Up");
        outtextxy(10, 70, "d = Down");
        outtextxy(10, 90, "ESC = Exit");

        ch = getch();

        if (ch == 'l' || ch == 'L')
        {
            x = x - step;
        }
        else if (ch == 'r' || ch == 'R')
        {
            x = x + step;
        }
        else if (ch == 'u' || ch == 'U')
        {
            y = y - step;
        }
        else if (ch == 'd' || ch == 'D')
        {
            y = y + step;
        }
        else if (ch == 27)
        {
            break;
        }

        // Prevent square from going outside screen
        if (x < 0)
            x = 0;

        if (x > getmaxx() - size)
            x = getmaxx() - size;

        if (y < 0)
            y = 0;

        if (y > getmaxy() - size)
            y = getmaxy() - size;
    }

    closegraph();
    return 0;
}


3.Increase/Decrease Circle

#include <graphics.h>
#include <conio.h>
#include <iostream.h>

int main()
{
    int gd = DETECT, gm;
    int x = 300, y = 250;
    int r = 50;
    char ch;

    initgraph(&gd, &gm, "");

    while (1)
    {
        cleardevice();

        // Draw circle
        circle(x, y, r);

        // Display instructions
        outtextxy(200, 50, "Press 'i' to Increase Radius");
        outtextxy(200, 70, "Press 'd' to Decrease Radius");
        outtextxy(200, 90, "Press 'ESC' to Exit");

        ch = getch();

        if (ch == 'i' || ch == 'I')
        {
            r = r + 15;
        }
        else if (ch == 'd' || ch == 'D')
        {
            if (r > 15)
                r = r - 15;
        }
        else if (ch == 27)
        {
            break;
        }
    }

    closegraph();

    return 0;
}

4. Bangladesh Flag 🇧🇩 – Moving Object

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;

    // Initial position of flag
    int x = 200, y = 150;
    int step = 15;

    char ch;

    initgraph(&gd, &gm, "");

    while (1)
    {
        cleardevice();

        // Draw flag pole
        line(x + 20, y, x + 20, y + 220);

        // Draw green flag
        setfillstyle(SOLID_FILL, GREEN);
        bar(x + 20, y + 20, x + 270, y + 150);

        // Draw red circle
        setfillstyle(SOLID_FILL, RED);
        fillellipse(x + 140, y + 85, 40, 40);

        // Display instructions
        outtextxy(10, 10, "l = Left");
        outtextxy(10, 30, "r = Right");
        outtextxy(10, 50, "u = Up");
        outtextxy(10, 70, "d = Down");
        outtextxy(10, 90, "ESC = Exit");

        ch = getch();

        if (ch == 'l' || ch == 'L')
            x = x - step;

        else if (ch == 'r' || ch == 'R')
            x = x + step;

        else if (ch == 'u' || ch == 'U')
            y = y - step;

        else if (ch == 'd' || ch == 'D')
            y = y + step;

        else if (ch == 27)
            break;

        // Prevent flag from going outside screen
        if (x < -20)
            x = -20;

        if (x > getmaxx() - 270)
            x = getmaxx() - 270;

        if (y < -20)
            y = -20;

        if (y > getmaxy() - 220)
            y = getmaxy() - 220;
    }

    closegraph();
    return 0;
}

5. House – Moving Object 🏠

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;

    // Initial position of house
    int x = 200, y = 150;
    int step = 15;

    char ch;

    initgraph(&gd, &gm, "");

    while (1)
    {
        cleardevice();

        // Draw house body
        rectangle(x + 50, y + 100, x + 250, y + 250);

        // Draw triangular roof
        line(x + 50, y + 100, x + 150, y + 20);
        line(x + 150, y + 20, x + 250, y + 100);
        line(x + 50, y + 100, x + 250, y + 100);

        // Draw door
        rectangle(x + 120, y + 170, x + 180, y + 250);

        // Draw left window
        rectangle(x + 70, y + 125, x + 110, y + 160);

        // Draw right window
        rectangle(x + 190, y + 125, x + 230, y + 160);

        // Display instructions
        outtextxy(10, 10, "l = Left");
        outtextxy(10, 30, "r = Right");
        outtextxy(10, 50, "u = Up");
        outtextxy(10, 70, "d = Down");
        outtextxy(10, 90, "ESC = Exit");

        ch = getch();

        if (ch == 'l' || ch == 'L')
            x = x - step;

        else if (ch == 'r' || ch == 'R')
            x = x + step;

        else if (ch == 'u' || ch == 'U')
            y = y - step;

        else if (ch == 'd' || ch == 'D')
            y = y + step;

        else if (ch == 27)
            break;

        // Prevent house from going outside screen
        if (x < -50)
            x = -50;

        if (x > getmaxx() - 250)
            x = getmaxx() - 250;

        if (y < -20)
            y = -20;

        if (y > getmaxy() - 250)
            y = getmaxy() - 250;
    }

    closegraph();
    return 0;
}


6.Microphone-moving

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;

    // Initial position of microphone
    int x = 250, y = 100;
    int step = 15;

    char ch;

    initgraph(&gd, &gm, "");

    while (1)
    {
        cleardevice();

        // Draw microphone head
        ellipse(x + 80, y + 60, 0, 360, 35, 50);

        // Draw microphone grill
        line(x + 50, y + 45, x + 110, y + 45);
        line(x + 48, y + 60, x + 112, y + 60);
        line(x + 50, y + 75, x + 110, y + 75);

        // Draw microphone handle
        line(x + 80, y + 110, x + 80, y + 210);

        // Draw microphone holder
        arc(x + 80, y + 110, 180, 360, 55);

        // Draw stand
        line(x + 80, y + 165, x + 80, y + 270);

        // Draw stand base
        line(x + 30, y + 270, x + 130, y + 270);

        // Display instructions
        outtextxy(10, 10, "l = Left");
        outtextxy(10, 30, "r = Right");
        outtextxy(10, 50, "u = Up");
        outtextxy(10, 70, "d = Down");
        outtextxy(10, 90, "ESC = Exit");

        ch = getch();

        if (ch == 'l' || ch == 'L')
            x = x - step;

        else if (ch == 'r' || ch == 'R')
            x = x + step;

        else if (ch == 'u' || ch == 'U')
            y = y - step;

        else if (ch == 'd' || ch == 'D')
            y = y + step;

        else if (ch == 27)
            break;

        // Prevent microphone from going outside screen
        if (x < 0)
            x = 0;

        if (x > getmaxx() - 160)
            x = getmaxx() - 160;

        if (y < 0)
            y = 0;

        if (y > getmaxy() - 270)
            y = getmaxy() - 270;
    }

    closegraph();
    return 0;
}

6.Computer-moving

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;

    // Initial position of computer
    int x = 150, y = 100;
    int step = 15;

    char ch;

    initgraph(&gd, &gm, "");

    while (1)
    {
        cleardevice();

        // Draw monitor outer body
        rectangle(x + 20, y + 20, x + 320, y + 210);

        // Draw monitor screen
        rectangle(x + 35, y + 35, x + 305, y + 195);

        // Draw monitor stand
        rectangle(x + 145, y + 210, x + 195, y + 250);

        // Draw monitor base
        line(x + 110, y + 250, x + 230, y + 250);

        // Draw keyboard
        rectangle(x + 20, y + 270, x + 280, y + 310);

        // Draw mouse
        ellipse(x + 320, y + 290, 0, 360, 15, 20);

        // Display instructions
        outtextxy(10, 10, "l = Left");
        outtextxy(10, 30, "r = Right");
        outtextxy(10, 50, "u = Up");
        outtextxy(10, 70, "d = Down");
        outtextxy(10, 90, "ESC = Exit");

        ch = getch();

        if (ch == 'l' || ch == 'L')
            x = x - step;

        else if (ch == 'r' || ch == 'R')
            x = x + step;

        else if (ch == 'u' || ch == 'U')
            y = y - step;

        else if (ch == 'd' || ch == 'D')
            y = y + step;

        else if (ch == 27)
            break;

        // Prevent computer from going outside screen
        if (x < -20)
            x = -20;

        if (x > getmaxx() - 335)
            x = getmaxx() - 335;

        if (y < -20)
            y = -20;

        if (y > getmaxy() - 310)
            y = getmaxy() - 310;
    }

    closegraph();
    return 0;
}



7. Happy Emoji 😊 – Moving Object

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;

    // Initial position of emoji
    int x = 250, y = 150;
    int step = 15;

    char ch;

    initgraph(&gd, &gm, "");

    while (1)
    {
        cleardevice();

        // Draw face
        circle(x + 100, y + 100, 80);

        // Draw left eye
        circle(x + 70, y + 80, 8);

        // Draw right eye
        circle(x + 130, y + 80, 8);

        // Draw smiling mouth
        arc(x + 100, y + 100, 200, 340, 40);

        // Display instructions
        outtextxy(10, 10, "l = Left");
        outtextxy(10, 30, "r = Right");
        outtextxy(10, 50, "u = Up");
        outtextxy(10, 70, "d = Down");
        outtextxy(10, 90, "ESC = Exit");

        ch = getch();

        if (ch == 'l' || ch == 'L')
            x = x - step;

        else if (ch == 'r' || ch == 'R')
            x = x + step;

        else if (ch == 'u' || ch == 'U')
            y = y - step;

        else if (ch == 'd' || ch == 'D')
            y = y + step;

        else if (ch == 27)
            break;

        // Prevent emoji from going outside screen
        if (x < -20)
            x = -20;

        if (x > getmaxx() - 180)
            x = getmaxx() - 180;

        if (y < -20)
            y = -20;

        if (y > getmaxy() - 180)
            y = getmaxy() - 180;
    }

    closegraph();
    return 0;
}


8. Sad Emoji 😢 – Moving Object

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;

    // Initial position of emoji
    int x = 250, y = 150;
    int step = 15;

    char ch;

    initgraph(&gd, &gm, "");

    while (1)
    {
        cleardevice();

        // Draw face
        circle(x + 100, y + 100, 80);

        // Draw eyes
        circle(x + 70, y + 80, 8);
        circle(x + 130, y + 80, 8);

        // Draw sad mouth
        arc(x + 100, y + 140, 20, 160, 35);

        // Draw tear
        ellipse(x + 145, y + 115, 0, 360, 8, 15);

        // Display instructions
        outtextxy(10, 10, "l = Left");
        outtextxy(10, 30, "r = Right");
        outtextxy(10, 50, "u = Up");
        outtextxy(10, 70, "d = Down");
        outtextxy(10, 90, "ESC = Exit");

        ch = getch();

        if (ch == 'l' || ch == 'L')
            x = x - step;

        else if (ch == 'r' || ch == 'R')
            x = x + step;

        else if (ch == 'u' || ch == 'U')
            y = y - step;

        else if (ch == 'd' || ch == 'D')
            y = y + step;

        else if (ch == 27)
            break;

        // Prevent emoji from going outside screen
        if (x < -20)
            x = -20;

        if (x > getmaxx() - 180)
            x = getmaxx() - 180;

        if (y < -20)
            y = -20;

        if (y > getmaxy() - 180)
            y = getmaxy() - 180;
    }

    closegraph();
    return 0;
}


Angry Emoji 😡 – Moving Object

#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;

    // Initial position of emoji
    int x = 250, y = 150;
    int step = 15;

    char ch;

    initgraph(&gd, &gm, "");

    while (1)
    {
        cleardevice();

        // Draw face
        circle(x + 100, y + 100, 80);

        // Draw eyes
        circle(x + 70, y + 100, 8);
        circle(x + 130, y + 100, 8);

        // Draw angry eyebrows
        line(x + 50, y + 65, x + 90, y + 85);
        line(x + 110, y + 85, x + 150, y + 65);

        // Draw angry mouth
        line(x + 65, y + 145, x + 135, y + 145);

        // Display instructions
        outtextxy(10, 10, "l = Left");
        outtextxy(10, 30, "r = Right");
        outtextxy(10, 50, "u = Up");
        outtextxy(10, 70, "d = Down");
        outtextxy(10, 90, "ESC = Exit");

        ch = getch();

        if (ch == 'l' || ch == 'L')
            x = x - step;

        else if (ch == 'r' || ch == 'R')
            x = x + step;

        else if (ch == 'u' || ch == 'U')
            y = y - step;

        else if (ch == 'd' || ch == 'D')
            y = y + step;

        else if (ch == 27)
            break;

        // Prevent emoji from going outside screen
        if (x < -20)
            x = -20;

        if (x > getmaxx() - 180)
            x = getmaxx() - 180;

        if (y < -20)
            y = -20;

        if (y > getmaxy() - 180)
            y = getmaxy() - 180;
    }

    closegraph();
    return 0;
}


3D Sphere

