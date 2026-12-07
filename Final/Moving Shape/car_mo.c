
#include <graphics.h>
#include <conio.h>
#include <dos.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    for(int x = -150; x < 640; x += 5)
    {
        cleardevice();
        setcolor(WHITE);
        setlinestyle(SOLID_LINE, 0, 3);

        // Body
        rectangle(x, 200, x+180, 270);

        // Roof
        line(x+35, 200, x+65, 160);
        line(x+65, 160, x+135, 160);
        line(x+135, 160, x+155, 200);

        // Windows
        line(x+70, 165, x+70, 200);
        line(x+110, 165, x+110, 200);

        // Wheels
        circle(x+40, 270, 20);
        circle(x+140, 270, 20);

        // Road
        line(0, 300, 640, 300);

        delay(50);
    }

    getch();
    closegraph();
    return 0;
}
