
#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    cleardevice();
    setcolor(WHITE);
    setlinestyle(SOLID_LINE, 0, 3);

    // Car body
    line(150, 280, 200, 280);
    line(200, 280, 250, 210);
    line(250, 210, 390, 210);
    line(390, 210, 450, 280);
    line(450, 280, 490, 280);
    line(490, 280, 490, 340);
    line(490, 340, 150, 340);
    line(150, 340, 150, 280);

    // Windows
    line(265, 220, 255, 275);
    line(265, 220, 320, 220);
    line(320, 220, 320, 275);
    line(335, 220, 385, 220);
    line(385, 220, 430, 275);
    line(320, 275, 430, 275);

    // Wheels
    circle(225, 340, 30);
    circle(420, 340, 30);

    getch();
    closegraph();
    return 0;
}
