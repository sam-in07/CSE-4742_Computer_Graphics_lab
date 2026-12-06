
#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    cleardevice();
    setcolor(WHITE);
    setlinestyle(SOLID_LINE, 0, 3);

    // Face
    circle(320, 220, 120);

    // Eyes
    circle(280, 185, 12);
    circle(360, 185, 12);

    // Smile
    arc(320, 220, 200, 340, 65);

    getch();
    closegraph();
    return 0;
}
