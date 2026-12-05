package numbertools;

/**
 * @author Dominik Hahne
 */
public class API {
    
    public static String getJapaneseNumber(long number) {
        if (number == 0L) {
            return "零"; //in Obenkyo: 零/O (aus "res\raw\d_4_16_numbers.xml")
        }
        if (number == 1L) {
            return "一";
        }
        if (number == 2L) {
            return "ニ";
        }
        if (number == 3L) {
            return "三";
        }
        if (number == 4L) {
            return "四";
        }
        if (number == 5L) {
            return "五";
        }
        if (number == 6L) {
            return "六";
        }
        if (number == 7L) {
            return "七";
        }
        if (number == 8L) {
            return "八";
        }
        if (number == 9L) {
            return "九";
        }
        if (number == 10L) {
            return "十";
        }
        if (String.valueOf(number).startsWith("1") && String.valueOf(number).length() == 2) {
            return "十" + getJapaneseNumber(Long.parseLong(String.valueOf(number).substring(1)));
        } else if (String.valueOf(number).length() == 2) {
            return getJapaneseNumber(Long.parseLong(String.valueOf(number).substring(0, 1))) + "十" + getJapaneseNumber(Long.parseLong(String.valueOf(number).substring(1)));
        }
        if (String.valueOf(number).startsWith("1") && String.valueOf(number).length() == 3) {
            return "百" + getJapaneseNumber(Long.parseLong(String.valueOf(number).substring(1)));
        } else if (String.valueOf(number).length() == 3) {
            return getJapaneseNumber(Long.parseLong(String.valueOf(number).substring(0, 1))) + "百" + getJapaneseNumber(Long.parseLong(String.valueOf(number).substring(1)));
        }
        if (String.valueOf(number).startsWith("1") && String.valueOf(number).length() == 4) {
            return "千" + getJapaneseNumber(Long.parseLong(String.valueOf(number).substring(1)));
        } else if (String.valueOf(number).length() == 4) {
            return getJapaneseNumber(Long.parseLong(String.valueOf(number).substring(0, 1))) + "千" + getJapaneseNumber(Long.parseLong(String.valueOf(number).substring(1)));
        }
        if (String.valueOf(number).length() >= 5 && String.valueOf(number).length() <= 8) {
            String lastfour = String.valueOf(number).substring(String.valueOf(number).length() - 4);
            String firstfour = String.valueOf(number).substring(0, String.valueOf(number).length() - 4);
            lastfour = getJapaneseNumber(Long.parseLong(lastfour));
            firstfour = getJapaneseNumber(Long.parseLong(firstfour));
            return firstfour + "万" + lastfour;
        }
        if (String.valueOf(number).length() >= 9 && String.valueOf(number).length() <= 12) {
            String lasteight = String.valueOf(number).substring(String.valueOf(number).length() - 8);
            String firstfour = String.valueOf(number).substring(0, String.valueOf(number).length() - 8);
            lasteight = getJapaneseNumber(Long.parseLong(lasteight));
            firstfour = getJapaneseNumber(Long.parseLong(firstfour));
            return firstfour + "億" + lasteight;
        }
        if (String.valueOf(number).length() >= 13 && String.valueOf(number).length() <= 16) {
            String lasttwelve = String.valueOf(number).substring(String.valueOf(number).length() - 12);
            String firstfour = String.valueOf(number).substring(0, String.valueOf(number).length() - 12);
            lasttwelve = getJapaneseNumber(Long.parseLong(lasttwelve));
            firstfour = getJapaneseNumber(Long.parseLong(firstfour));
            return firstfour + "兆" + lasttwelve;
        }
        return null;
    }
    
    public static String getGermanNumber(long number) {
        if (number == 0L) {
            return "Null";
        } else if (number == 1L) {
            return "Eins";
        } else if (number == 2L) {
            return "Zwei";
        } else if (number == 3L) {
            return "Drei";
        } else if (number == 4L) {
            return "Vier";
        } else if (number == 5L) {
            return "Fünf";
        } else if (number == 6L) {
            return "Sechs";
        } else if (number == 7L) {
            return "Sieben";
        } else if (number == 8L) {
            return "Acht";
        } else if (number == 9L) {
            return "Neun";
        } else if (number == 10L) {
            return "Zehn";
        } else if (number == 11L) {
            return "Elf";
        } else if (number == 12L) {
            return "Zwölf";
        } else if (String.valueOf(number).startsWith("1") && String.valueOf(number).length() == 2) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(1)), false, false, false) + "zehn";
        } else if (number == 20) {
            return "Zwanzig";
        } else if (String.valueOf(number).startsWith("2") && String.valueOf(number).length() == 2) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(1)), false, true, true) + "undzwanzig";
        } else if (number == 30) {
            return "Dreißig";
        } else if (String.valueOf(number).startsWith("3") && String.valueOf(number).length() == 2) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(1)), false, true, true) + "unddreißig";
        } else if (String.valueOf(number).endsWith("0") && String.valueOf(number).length() == 2) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 1)), false, false, false) + "zig";
        } else if (String.valueOf(number).length() == 2) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(1)), false, true, true) + "und" + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 1)), false, false, false).toLowerCase() + "zig";
        } else if (number >= 100L && number < 1000L && number % 100L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 1)), false, true, true) + "hundert";
        } else if (number >= 100L && number < 1000L && number % 100L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 1)), false, true, true) + "hundert" + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(1)), true, true, true).toLowerCase();
        } else if (number >= 1000L && number < 10000L && number % 1000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 1)), false, true, true) + "tausend";
        } else if (number >= 1000L && number < 10000L && number % 1000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 1)), false, true, true) + "tausend" + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(1)), true, true, true).toLowerCase();
        } else if (number >= 10000L && number < 100000L && number % 1000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 2)), false, true, true) + "tausend";
        } else if (number >= 10000L && number < 100000L && number % 1000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 2)), false, true, true) + "tausend" + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(2)), true, true, true).toLowerCase();
        } else if (number >= 100000L && number < 1000000L && number % 1000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 3)), false, true, true) + "tausend";
        } else if (number >= 100000L && number < 1000000L && number % 1000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 3)), false, true, true) + "tausend" + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(3)), true, true, true).toLowerCase();
        } else if (number >= 1000000L && number < 2000000L && number % 100000L == 0) {
            return "Eine Million";
        } else if (number >= 1000000L && number < 2000000L && number % 100000L != 0) {
            return "Eine Million " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(1)), true, true, true);
        } else if (number >= 1000000L && number < 10000000L && number % 1000000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 1)), false, true, true) + " Millionen";
        } else if (number >= 1000000L && number < 10000000L && number % 1000000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 1)), false, true, true) + " Millionen " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(1)), true, true, true);
        } else if (number >= 10000000L && number < 100000000L && number % 1000000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 2)), false, true, true) + " Millionen";
        } else if (number >= 10000000L && number < 100000000L && number % 1000000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 2)), false, true, true) + " Millionen " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(2)), true, true, true);
        } else if (number >= 100000000L && number < 1000000000L && number % 1000000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 3)), false, true, true) + " Millionen";
        } else if (number >= 100000000L && number < 1000000000L && number % 1000000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 3)), false, true, true) + " Millionen " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(3)), true, true, true);
        } else if (number >= 1000000000L && number < 2000000000L && number % 1000000000L == 0) {
            return "Eine Milliarde";
        } else if (number >= 1000000000L && number < 2000000000L && number % 1000000000L != 0) {
            return "Eine Milliarde " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(1)), true, true, true);
        } else if (number >= 1000000000L && number < 1000000000L && number % 1000000000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 1)), false, true, true) + " Milliarden";
        } else if (number >= 1000000000L && number < 1000000000L && number % 1000000000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 1)), false, true, true) + " Milliarden " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(1)), true, true, true);
        } else if (number >= 10000000000L && number < 100000000000L && number % 1000000000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 2)), false, true, true) + " Milliarden";
        } else if (number >= 10000000000L && number < 100000000000L && number % 1000000000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 2)), false, true, true) + " Milliarden " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(2)), true, true, true);
        } else if (number >= 100000000000L && number < 1000000000000L && number % 1000000000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 3)), false, true, true) + " Milliarden";
        } else if (number >= 100000000000L && number < 1000000000000L && number % 1000000000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 3)), false, true, true) + " Milliarden " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(3)), true, true, true);
        } else if (number >= 1000000000000L && number < 2000000000000L && number % 1000000000000L == 0) {
            return "Eine Billion";
        } else if (number >= 1000000000000L && number < 2000000000000L && number % 1000000000000L != 0) {
            return "Eine Billion " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(1)), true, true, true);
        } else if (number >= 1000000000000L && number < 10000000000000L && number % 1000000000000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 1)), false, true, true) + " Billionen";
        } else if (number >= 1000000000000L && number < 10000000000000L && number % 1000000000000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 1)), false, true, true) + " Billionen " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(1)), true, true, true);
        } else if (number >= 10000000000000L && number < 100000000000000L && number % 1000000000000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 2)), false, true, true) + " Billionen";
        } else if (number >= 10000000000000L && number < 100000000000000L && number % 1000000000000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 2)), false, true, true) + " Billionen " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(2)), true, true, true);
        } else if (number >= 100000000000000L && number < 1000000000000000L && number % 1000000000000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 3)), false, true, true) + " Billionen";
        } else if (number >= 100000000000000L && number < 1000000000000000L && number % 1000000000000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 3)), false, true, true) + " Billionen " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(3)), true, true, true);
        } else if (number >= 1000000000000000L && number < 2000000000000000L && number % 1000000000000000L == 0) {
            return "Eine Billiarde";
        } else if (number >= 1000000000000000L && number < 2000000000000000L && number % 1000000000000000L != 0) {
            return "Eine Billiarde " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(1)), true, true, true);
        } else if (number >= 1000000000000000L && number < 10000000000000000L && number % 1000000000000000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 1)), false, true, true) + " Billiarden";
        } else if (number >= 1000000000000000L && number < 10000000000000000L && number % 1000000000000000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 1)), false, true, true) + " Billiarden " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(1)), true, true, true);
        } else if (number >= 10000000000000000L && number < 100000000000000000L && number % 1000000000000000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 2)), false, true, true) + " Billiarden";
        } else if (number >= 10000000000000000L && number < 100000000000000000L && number % 1000000000000000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 2)), false, true, true) + " Billiarden " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(2)), true, true, true);
        } else if (number >= 100000000000000000L && number < 1000000000000000000L && number % 1000000000000000L == 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 3)), false, true, true) + " Billiarden";
        } else if (number >= 100000000000000000L && number < 1000000000000000000L && number % 1000000000000000L != 0) {
            return getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(0, 3)), false, true, true) + " Billiarden " + getGermanOneSixOrSeven(Integer.parseInt(String.valueOf(number).substring(3)), true, true, true);
        }
        //weiter mit Trillionen
        return null;
    }
    
    private static String getGermanOneSixOrSeven(int number, boolean WithOneS, boolean WithSixS, boolean WithEN) {
        if (number == 1) {
            if (WithOneS)
                return "Eins";
            else
                return "Ein";
        }
        if (number == 6) {
            if (WithSixS)
                return "Sechs";
            else
                return "Sech";
        }
        if (number == 7) {
            if (WithEN)
                return "Sieben";
            else
                return "Sieb";
        }
        return getGermanNumber(Long.parseLong(String.valueOf(number)));
    }
}
