
#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    cleardevice();
    setcolor(WHITE);
    setlinestyle(SOLID_LINE, 0, 3);

    // 1. Ceiling Holder
    rectangle(290, 50, 350, 70);

    // 2. Fan Rod
    line(320, 70, 320, 150);

    // 3. Fan Blades
    ellipse(320, 115, 0, 360, 18, 65);
    ellipse(245, 260, 0, 360, 65, 18);
    ellipse(395, 260, 0, 360, 65, 18);

    // 4. Fan Center
    circle(320, 220, 25);
    circle(320, 220, 10);

    // 5. Blade Connections
    line(320, 195, 320, 180);
    line(298, 232, 270, 260);
    line(342, 232, 370, 260);

    getch();
    closegraph();

    return 0;
}
