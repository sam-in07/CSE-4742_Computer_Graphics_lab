
#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    cleardevice();
    setcolor(WHITE);
    setlinestyle(SOLID_LINE, 0, 3);

    // House body
    rectangle(180, 220, 460, 420);

    // Roof
    line(180, 220, 320, 100);
    line(320, 100, 460, 220);

    // Door
    rectangle(285, 310, 355, 420);
    circle(340, 365, 4);

    // Windows
    rectangle(205, 260, 265, 315);
    rectangle(375, 260, 435, 315);

    line(235, 260, 235, 315);
    line(205, 287, 265, 287);

    line(405, 260, 405, 315);
    line(375, 287, 435, 287);

    // Ground
    line(120, 420, 520, 420);

    getch();
    closegraph();
    return 0;
}
