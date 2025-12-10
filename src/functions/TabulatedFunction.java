package functions;

public class TabulatedFunction {

    private FunctionPoint[] funct;
    private int len;

    public TabulatedFunction(double leftX, double rightX, int pointsCount)
    {
        this.funct = new FunctionPoint[pointsCount];
        this.len = pointsCount;
        double step = (rightX - leftX) / (pointsCount - 1);
        for (int i = 0; i < pointsCount; ++i) {
            funct[i] = new FunctionPoint((leftX + i * step), 0);
        }
}

    public TabulatedFunction(double leftX, double rightX, double[] values)
    {
        this.funct = new FunctionPoint[values.length];
        this.len=values.length;
        double step = (rightX - leftX) / (len - 1);
        for (int i = 0; i < len; ++i) {
            funct[i] = new FunctionPoint((leftX + i * step), values[i]);
        }
    }

    public double getLeftDomainBorder()
    {
        return funct[0].getX();
    }

    public double getRightDomainBorder()
    {
        return funct[len-1].getX();
    }

    public double getFunctionValue(double x)
    {
        if (x<getLeftDomainBorder() || x>getRightDomainBorder()) {
            return Double.NaN;
        }
        else {
            int i = 0;
            while(i < len && funct[i].getX() < x) {
                i++;
            }
            if (funct[i].getX() == x) {
                return funct[i].getY();
            }
        else {
            double x1=funct[i-1].getX();
            double y1=funct[i-1].getY();
            double x2=funct[i].getX();
            double y2=funct[i].getY();
            double y = (y1 + (x - x1) * (y2 - y1) / (x2 - x1));
            return y;
        }

        }
    }
    public int getPointsCount()
    {
        return len;
    }
    public FunctionPoint getPoint(int index)
    {
        return new FunctionPoint(funct[index]);
    }
    public void setPoint(int index, FunctionPoint point) {
        if(index < len - 1 && funct[index+1].getX() > point.getX()){
            return;
        }
        if(index > 0 && funct[index-1].getX() < point.getX()){
            return;
        }
        funct[index]=new FunctionPoint(point);
    }
    public double getPointX(int index)
    {
        return funct[index].getX();
    }
    public void setPointX(int index, double x)
    {
        if(index < len - 1 && funct[index+1].getX() > x){
            return;
        }
        if(index > 0 && funct[index-1].getX() < x){
            return;
        }
        funct[index] = new FunctionPoint (x, funct[index].getY());
    }
    public double getPointY(int index)
    {
        return funct[index].getY();
    }
    public void setPointY(int index, double y)
    {
        funct[index] = new FunctionPoint (funct[index].getX(),y);
    }
    public void deletePoint(int index)
    {
        if (index<len){
            System.arraycopy(funct,index+1, funct,index,len-index-1);
            funct[len-1]=null;
            len--;
        }
    }
    public void addPoint(FunctionPoint point)
    {
        int i=0;
        while((i<len && funct[i].getX()<point.getX())){
            ++i;
        }
        if ((i<len && funct[i].getX() != point.getX()) || (i==len && funct[i-1].getX() != point.getX())){
            FunctionPoint[] array = new FunctionPoint[len+1];
            System.arraycopy(funct, 0, array, 0, i);
            array[i] = new FunctionPoint(point);
            System.arraycopy(funct, i, array, i + 1, len - i);
            len++;
            funct = array;
        }
        else {
            System.arraycopy(funct, i, funct, i + 1, len - i);
            funct[i] = new FunctionPoint(point);
            len++;
        }
    }
}