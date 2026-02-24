package com.jyy.rbc.Block.BBHelper;

import net.minecraft.util.math.AxisAlignedBB;

public class BoundingBox extends AxisAlignedBB
{

    public BoundingBox(double minX,double minY,double minZ,double maxX,double maxY,double maxZ)
    {
        super(minX,minY,minZ,maxX,maxY,maxZ);
    }
}
