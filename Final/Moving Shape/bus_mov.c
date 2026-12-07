
#include <graphics.h>
#include <conio.h>
#include <dos.h>

void bus(int x)
{
    setcolor(WHITE);
    setlinestyle(SOLID_LINE, 0, 3);

    // Bus body
    rectangle(x, 180, x+220, 290);

    // Windows
    rectangle(x+15, 195, x+65, 245);
    rectangle(x+75, 195, x+125, 245);
    rectangle(x+135, 195, x+185, 245);

    // Wheels
    circle(x+50, 290, 22);
    circle(x+175, 290, 22);

    // Road
    line(0, 315, 640, 315);
}

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    for(int x = -230; x < 640; x += 5)
    {
        cleardevice();

        bus(x);

        delay(50);
    }

    getch();
    closegraph();
    return 0;
}
