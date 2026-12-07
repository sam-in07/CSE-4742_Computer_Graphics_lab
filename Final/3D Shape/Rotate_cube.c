#include <GL/glut.h>
float x = 0, y = 0, z = 0;
void display()
{
 glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
 glLoadIdentity();
 glTranslatef(0, 0, -5);
 glRotatef(x, 1, 0, 0);
 glRotatef(y, 0, 1, 0);
 glRotatef(z, 0, 0, 1);
 glBegin(GL_QUADS);
 // Front face
 glColor3f(1, 0, 0);
 glVertex3f(-1, -1, 1); glVertex3f( 1, -1, 1);
 glVertex3f( 1, 1, 1); glVertex3f(-1, 1, 1);
 // Back face
 glColor3f(0, 1, 0);
 glVertex3f(-1, -1, -1); glVertex3f(-1, 1, -1);
 glVertex3f( 1, 1, -1); glVertex3f( 1, -1, -1);
 // Top face
 glColor3f(0, 0, 1);
 glVertex3f(-1, 1, -1); glVertex3f(-1, 1, 1);
 glVertex3f( 1, 1, 1); glVertex3f( 1, 1, -1);
 // Bottom face
 glColor3f(1, 1, 0);
 glVertex3f(-1, -1, -1); glVertex3f( 1, -1, -1);
 glVertex3f( 1, -1, 1); glVertex3f(-1, -1, 1);
 // Right face
 glColor3f(1, 0, 1);
 glVertex3f(1, -1, -1); glVertex3f(1, 1, -1);
 glVertex3f(1, 1, 1); glVertex3f(1, -1, 1);
 // Left face
 glColor3f(0, 1, 1);
 glVertex3f(-1, -1, -1); glVertex3f(-1, -1, 1);
 glVertex3f(-1, 1, 1); glVertex3f(-1, 1, -1);
 glEnd();
 glutSwapBuffers();
}
void update(int value)
{
 x += 1;
 y += 1;
 z += 1;
glutPostRedisplay();
 glutTimerFunc(16, update, 0);
}
void init()
{
 glEnable(GL_DEPTH_TEST);
 glClearColor(0, 0, 0, 1);
 glMatrixMode(GL_PROJECTION);
 gluPerspective(45, 1, 1, 100);
 glMatrixMode(GL_MODELVIEW);
}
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
    
    
    
    