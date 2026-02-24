package com.jyy.rbc.math;

public class MathHelper
{
    /**
     *
     * @param n the integer included in the factorial calculation
     * @return 1 * 2 * ... * n (which is also n!)
     */
    public static long fact(int n) throws Exception
    {
        if (n > 1)
        {
            return n * fact(n - 1);
        }
        else if (n == 0)
        {
            return 1;
        }
        else if (n < 0)
        {
            throw new Exception("the integer parameter in the factorial calculation should be no less than 0");
        }
        return n;
    }

    /**
     * A permutation is an ordered sequence of elements selected from a given finite set, without repetitions, and not necessarily using all elements of the given set.
     *
     * @param n the n in the calculation P(n,r)
     * @param r the r in the calculation P(n,r)
     * @return P(n,r)
     *
     */
    public static long perm(int n,int r) throws Exception
    {
        if (n < r || n < 0) throw new Exception("you should review the math book precisely !");
        return fact(n) / fact(n - r);
    }

    /**
     * A combination is an un-ordered collection of distinct elements, usually of a prescribed size and taken from a given set.
     * @param n the n in the calculation C(n,r)
     * @param r the r in the calculation C(n,r)
     * @return C(n,r)
     */
    public static long comb(int n,int r) throws Exception
    {
        if (n < r || n < 0) throw new Exception("you should review the math book precisely !");
        return fact(n) / ( fact(r) * fact(n - r));
    }

}
