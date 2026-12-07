
#include <graphics.h>
#include <conio.h>
#include <dos.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    for(int x = 50; x < 600; x += 5)
    {
        cleardevice();
        setcolor(WHITE);
        setlinestyle(SOLID_LINE, 0, 3);

        // Bird body
        ellipse(x, 200, 0, 360, 40, 20);

        // Head
        circle(x+35, 185, 15);

        // Beak
        line(x+48, 185, x+65, 180);
        line(x+48, 185, x+65, 190);

        // Wings
        line(x, 200, x-20, 155);
        line(x-20, 155, x+10, 180);

        // Tail
        line(x-40, 200, x-65, 180);
        line(x-40, 200, x-65, 220);

        // Eye
        circle(x+40, 180, 2);

        delay(50);
    }

    getch();
    closegraph();
    return 0;
}
