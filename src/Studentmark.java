 import java.util.Scanner;
  class Student
  {
      Scanner scn = new Scanner(System.in);
    static  int tamil;
     static int english;
     static int maths;
    static   int science;
      static int social;

      public void getMark()
      {
          System.out.println("enter the tamil mark");
          tamil = scn.nextInt();
          System.out.println("enter the english mark");
          english = scn.nextInt();
          System.out.println("enter the maths mark");
          maths = scn.nextInt();
          System.out.println("enter the science mark");
          science = scn.nextInt();
          System.out.println("enter the social mark");
          social = scn.nextInt();
      }
  }
          class Studentmarktotal
          {
              public void marktotal()
              {
                  int total = Student.tamil + Student.english + Student.maths + Student.science + Student.social;
                  System.out.println("the total mark is=" + total);
                  double percentage = ((double) total / 500) * 100;
                  System.out.println("the percentage is=" + percentage);
                      if (Student.tamil >= 35)
                      {
                          System.out.println("pass the tamil exam");
                      }
                      else
                      {
                          System.out.println("fail the tamil exam");
                      }
                      if (Student.english >= 35)
                      {
                          System.out.println("pass the english exam");
                      }
                      else
                      {
                          System.out.println("fail the english exam");
                      }
                      if (Student.maths >= 35)
                      {
                          System.out.println("pass the maths exam");
                      }
                      else
                      {
                          System.out.println("fail the maths exam");
                      }
                      if (Student.science >= 35)
                      {
                          System.out.println("pass the science exam");
                      }
                      else
                      {
                          System.out.println("fail the science exam");
                      }
                      if (Student.social >= 35)
                      {
                          System.out.println("pass the social exam");
                      }
                      else
                      {
                          System.out.println("fail the social exam");
                      }
                      if(total>=450)
                      {
                          System.out.println("A grade");
                      } else if (total>=400)
                      {
                         System.out.println("B grade");
                      } else if (total>=350)
                      {
                          System.out.println("C grade");
                      } else if (total>=300)
                      {
                       System.out.println("D grade");
                      }
                      else if(total>=250)
                      {
                          System.out.println("E grade");
                      }
                      else
                      {
                          System.out.println("Not eligible for grade");
                      }
              }
              public void markavg()
              {
                  double avg = Student.tamil + Student.english + Student.maths + Student.science + Student.social;
                  avg = avg / 5 ;
                  System.out.println("the avg is =" + avg);
              }
              public void getMarklist()
              {
                  marktotal();
                  markavg();
              }
          }
           public class Studentmark
           {
              public static void main(String[]args)
               {
                  Student obj1=new Student();
                  Studentmarktotal obj2=new Studentmarktotal();
                  obj1.getMark();
                  obj2.getMarklist();
               }
           }
