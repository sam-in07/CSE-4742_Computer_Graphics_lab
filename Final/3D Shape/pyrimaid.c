
#include <GL/glut.h>

float angle = 0;

void display()
{
    glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

    glLoadIdentity();
    glTranslatef(0, 0, -6);

    glRotatef(angle, 0, 1, 0);

    glColor3f(1, 1, 0);

    glBegin(GL_TRIANGLES);

    // Front
    glVertex3f(0, 1, 0);
    glVertex3f(-1, -1, 1);
    glVertex3f(1, -1, 1);

    // Right
    glVertex3f(0, 1, 0);
    glVertex3f(1, -1, 1);
    glVertex3f(1, -1, -1);

    // Back
    glVertex3f(0, 1, 0);
    glVertex3f(1, -1, -1);
    glVertex3f(-1, -1, -1);

    // Left
    glVertex3f(0, 1, 0);
    glVertex3f(-1, -1, -1);
    glVertex3f(-1, -1, 1);

    glEnd();

    glFlush();
    glutSwapBuffers();
}

void update(int value)
{
    angle += 2;

    if(angle >= 360)
        angle = 0;

    glutPostRedisplay();
    glutTimerFunc(16, update, 0);
}

int main(int argc, char** argv)
{
    glutInit(&argc, argv);
    glutInitDisplayMode(GLUT_DOUBLE | GLUT_RGB | GLUT_DEPTH);
    glutInitWindowSize(600, 500);
    glutCreateWindow("Animated Pyramid");

    glEnable(GL_DEPTH_TEST);

    glMatrixMode(GL_PROJECTION);
    gluPerspective(45, 1.2, 1, 100);

    glMatrixMode(GL_MODELVIEW);

    glutDisplayFunc(display);
    glutTimerFunc(16, update, 0);

    glutMainLoop();

    return 0;
}
