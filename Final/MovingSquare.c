
#include <graphics.h>
#include <conio.h>

int main()
{
    int gd = DETECT, gm;

    // Initial position of square
    int x = 280, y = 200;
    int size = 80;
    int step = 15;

    char ch;

    initgraph(&gd, &gm, "");

    while (1)
    {
        cleardevice();

        // Draw square
        rectangle(x, y, x + size, y + size);

        // Display instructions
        outtextxy(10, 10, "l = Left");
        outtextxy(10, 30, "r = Right");
        outtextxy(10, 50, "u = Up");
        outtextxy(10, 70, "d = Down");
        outtextxy(10, 90, "ESC = Exit");

        ch = getch();

        if (ch == 'l' || ch == 'L')
        {
            x = x - step;
        }
        else if (ch == 'r' || ch == 'R')
        {
            x = x + step;
        }
        else if (ch == 'u' || ch == 'U')
        {
            y = y - step;
        }
        else if (ch == 'd' || ch == 'D')
        {
            y = y + step;
        }
        else if (ch == 27)
        {
            break;
        }

        // Prevent square from going outside screen
        if (x < 0)
            x = 0;

        if (x > getmaxx() - size)
            x = getmaxx() - size;

        if (y < 0)
            y = 0;

        if (y > getmaxy() - size)
            y = getmaxy() - size;
    }

    closegraph();
    return 0;
}
