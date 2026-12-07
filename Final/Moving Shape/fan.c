
#include <graphics.h>
#include <conio.h>
#include <math.h>
#include <dos.h>

#define PI 3.14159

int main()
{
    int gd = DETECT, gm;
    initgraph(&gd, &gm, "");

    float angle = 0;
    int cx = 320, cy = 250;

    while(!kbhit())
    {
        cleardevice();

        // Fan Rod
        setcolor(WHITE);
        setlinestyle(SOLID_LINE, 0, 5);
        line(cx, 40, cx, cy);

        // Fan Blades
        for(int i = 0; i < 3; i++)
        {
            float a = angle + i * 2 * PI / 3;

            int x1 = cx + 35 * cos(a);
            int y1 = cy + 35 * sin(a);

            int x2 = cx + 145 * cos(a);
            int y2 = cy + 145 * sin(a);

            int px = 30 * cos(a + PI/2);
            int py = 30 * sin(a + PI/2);

            int p1x = x1 + px;
            int p1y = y1 + py;

            int p2x = x2 + px * 0.45;
            int p2y = y2 + py * 0.45;

            int p3x = x2 - px * 0.45;
            int p3y = y2 - py * 0.45;

            int p4x = x1 - px;
            int p4y = y1 - py;

            setfillstyle(SOLID_FILL, LIGHTBLUE);
            setcolor(WHITE);

            int points[] = {
                p1x, p1y,
                p2x, p2y,
                p3x, p3y,
                p4x, p4y,
                p1x, p1y
            };

            fillpoly(5, points);
        }

        // Center Hub
        setcolor(WHITE);
        setfillstyle(SOLID_FILL, RED);
        fillellipse(cx, cy, 25, 25);

        // Inner Center
        setfillstyle(SOLID_FILL, YELLOW);
        fillellipse(cx, cy, 10, 10);

        delay(30);
        angle += 0.12;
    }

    closegraph();
    return 0;
}
