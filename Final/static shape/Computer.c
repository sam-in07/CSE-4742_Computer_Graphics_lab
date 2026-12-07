
#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    cleardevice();
    setcolor(WHITE);
    setlinestyle(SOLID_LINE, 0, 3);

    // Monitor
    rectangle(200, 100, 440, 260);
    rectangle(215, 115, 425, 245);

    // Stand
    line(320, 260, 320, 310);
    line(270, 310, 370, 310);

    // Keyboard
    rectangle(230, 330, 410, 365);
    line(250, 342, 390, 342);
    line(250, 352, 390, 352);

    // Mouse
    ellipse(445, 345, 0, 360, 15, 22);
    line(445, 323, 445, 345);

    getch();
    closegraph();
    return 0;
}
