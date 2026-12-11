public class Process {

    protected void total(int[][][] score, int[][][] result) {
        for (int i = 0; i < score.length; i++) {
            for (int j = 0; j < score[i].length; j++) {
                for (int k = Macro.Subject.KOR.ordinal(); k <= Macro.Subject.MATH.ordinal(); k++) {
                    result[i][j][Macro.Item.SUM.ordinal()] += score[i][j][k];
                }
            }
        }

    }

    protected void classRanking(String[][][] grade, int[][][] score, int[][][] result) {
     /*  for (int i = 0; i < score.length; i++) {
           for (int j = 0; j < score[i].length; j++) {
               for (int k = 0; k < score[i].length - 1; k++) {
                   if (result[i][j][Macro.Item.SUM.ordinal()] >
                       result[i][k][Macro.Item.SUM.ordinal()]) {
                       String[] temp = grade[i][k];
                       grade[i][k] = grade[i][j];
                       grade[i][j] = temp;

                       int[] test = score[i][k];
                       score[i][k] = score[i][j];
                       score[i][j] = test;

                       test = result[i][k];
                       result[i][k] = result[i][j];
                       result[i][j] = test;
                   }
               }
           }
       }

       for (int i = 0; i < grade.length; i++) {
           for (int j = 0; j < grade[i].length; j++) {
               result[i][j][Macro.Item.CLASSRANK.ordinal()] = j + 1;
           }
       }

       for (int i = 0; i < grade.length; i++) {
           for (int j = 0; j < grade[i].length - 1; j++) {
               if (result[i][j + 1][Macro.Item.SUM.ordinal()] ==
                       result[i][j][Macro.Item.SUM.ordinal()]) {
                   result[i][j + 1][Macro.Item.CLASSRANK.ordinal()] =
                           result[i][j][Macro.Item.CLASSRANK.ordinal()];
               }
           }
       } */

        for (int i = 0; i < score.length; i++) {
            for (int j = 0; j < score[i].length; j++) {
                result[i][j][Macro.Item.CLASSRANK.ordinal()] = 1;
                for (int k = 0; k < score[i].length; k++) {
                    if (result[i][k][Macro.Item.SUM.ordinal()] >
                            result[i][j][Macro.Item.SUM.ordinal()]) {
                        result[i][j][Macro.Item.CLASSRANK.ordinal()]++;
                    }
                }
            }
        }
    }

    protected void gradeRanking(int[][][] score, int[][][] result) {
        for (int i = 0; i < score.length; i++) {
            for (int j = 0; j < score[i].length; j++) {
                result[i][j][Macro.Item.GRADERANK.ordinal()] = 1;
                for (int k = 0; k < score.length; k++) {
                    for (int l = 0; l < score[k].length; l++) {
                        if (result[k][l][Macro.Item.SUM.ordinal()] >
                                result[i][j][Macro.Item.SUM.ordinal()] ) {
                            result[i][j][Macro.Item.GRADERANK.ordinal()]++;
                        }
                    }
                }
            }
        }
    }

    public void resort(String[][][] grade, int[][][] score, int[][][] result) {
        for (int i = 0; i < score.length; i++) {
            for (int j = 0; j < score[i].length; j++) {
                for (int k = 0; k < score[i].length - 1; k++) {
                    if (grade[i][j][Macro.Student.ID.ordinal()].compareTo(
                            grade[i][k][Macro.Student.ID.ordinal()]) > 0) {

                        String[] temp = grade[i][k];
                        grade[i][k] = grade[i][j];
                        grade[i][j] = temp;

                        int[] test = score[i][k];
                        score[i][k] = score[i][j];
                        score[i][j] = test;

                        test = result[i][k];
                        result[i][k] = result[i][j];
                        result[i][j] = test;
                    }
                }
            }
        }

    }
}