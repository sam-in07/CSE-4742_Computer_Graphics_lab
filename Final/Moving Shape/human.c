
#include <graphics.h>
#include <conio.h>
#include <dos.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    int x, i;

    for(x = 50; x < 550; x += 10)
    {
        cleardevice();
        setcolor(WHITE);
        setlinestyle(SOLID_LINE, 0, 3);

        // Head
        circle(x, 100, 20);

        // Body
        line(x, 120, x, 200);

        // Hands
        if((x / 10) % 2 == 0)
        {
            line(x, 140, x-30, 170);
            line(x, 140, x+30, 170);

            // Legs
            line(x, 200, x-30, 250);
            line(x, 200, x+30, 250);
        }
        else
        {
            line(x, 140, x-30, 150);
            line(x, 140, x+30, 150);

            // Legs
            line(x, 200, x-30, 220);
            line(x, 200, x+30, 260);
        }

        delay(100);
    }

    getch();
    closegraph();
    return 0;
}
