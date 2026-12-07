
#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    setcolor(WHITE);
    setlinestyle(SOLID_LINE, 0, 3);

    // ID Card
    rectangle(180, 120, 460, 340);

    // Photo section
    rectangle(205, 155, 295, 265);
    circle(250, 195, 22);
    arc(250, 275, 45, 135, 40);

    // Text lines
    line(320, 170, 430, 170);
    line(320, 205, 430, 205);
    line(320, 240, 410, 240);
    line(205, 300, 430, 300);

    getch();
    closegraph();
    return 0;
}
