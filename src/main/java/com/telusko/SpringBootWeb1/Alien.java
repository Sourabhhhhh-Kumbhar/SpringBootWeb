package com.telusko.SpringBootWeb1;

/**
 * Simple model bean representing an "Alien".
 * Carries the ID and name submitted through the index.jsp form
 * and rendered on result.jsp via the ${alien} EL expression.
 */
public class Alien
{
    /** Unique identifier for the alien, bound from the "aid" form field. */
    private int aid;

    /** Name of the alien, bound from the "aname" form field. */
    private String aname;

    /** Returns the alien's ID. */
    public int getAid() {
        return aid;
    }

    /** Sets the alien's ID. */
    public void setAid(int aid) {
        this.aid = aid;
    }

    /** Returns the alien's name. */
    public String getAname() {
        return aname;
    }

    /** Sets the alien's name. */
    public void setAname(String aname) {
        this.aname = aname;
    }

    /** Human-readable representation shown by ${alien} on result.jsp. */
    @Override
    public String toString() {
        return "Alien{" +
                "aid=" + aid +
                ", aname='" + aname + '\'' +
                '}';
    }
}
