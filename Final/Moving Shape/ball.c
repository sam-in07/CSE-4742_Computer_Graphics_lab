
#include <graphics.h>
#include <conio.h>
#include <dos.h>

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    int y = 100, d = 5;

    for(int i = 0; i < 300; i++)
    {
        cleardevice();
        setcolor(WHITE);

        // Ball
        circle(320, y, 30);

        // Ground
        line(0, 400, 640, 400);

        y = y + d;

        if(y >= 370 || y <= 100)
            d = -d;

        delay(30);
    }

    getch();
    closegraph();
    return 0;
}
