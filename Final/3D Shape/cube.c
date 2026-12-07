
#include <GL/glut.h>

void display()
{
    glClear(GL_COLOR_BUFFER_BIT);

    glColor3f(1.0, 1.0, 1.0);
    glLineWidth(3.0);

    // Pyramid Base
    glBegin(GL_LINE_LOOP);
        glVertex2f(-0.6, -0.5);
        glVertex2f(0.3, -0.5);
        glVertex2f(0.7, -0.1);
        glVertex2f(-0.2, -0.1);
    glEnd();

    // Pyramid Top
    glBegin(GL_LINES);
        glVertex2f(0.0, 0.8);
        glVertex2f(-0.6, -0.5);

        glVertex2f(0.0, 0.8);
        glVertex2f(0.3, -0.5);

        glVertex2f(0.0, 0.8);
        glVertex2f(0.7, -0.1);

        glVertex2f(0.0, 0.8);
        glVertex2f(-0.2, -0.1);
    glEnd();

    glFlush();
}

int main(int argc, char** argv)
{
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_SINGLE | GLUT_RGB);
    glutInitWindowSize(600, 500);
    glutCreateWindow("3D Pyramid Transformation");
    glClearColor(0, 0, 0, 1);

    glutDisplayFunc(display);
    glutMainLoop();

    return 0;
}
