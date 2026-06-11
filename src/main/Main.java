package main;

import admin.Books;
import admin.Members;
import booksissue.BorrowBooks;
import booksissue.SearchBook;
import booksreturn.Booksreturn;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

import static database.DBConnection.getConnection;

public class Main {
    public static void main(String[] args) {
        int ch;
        Books book = new Books();
        Booksreturn booksreturn = new Booksreturn();
        Members member = new Members();
        BorrowBooks borrow = new BorrowBooks();
        SearchBook search = new SearchBook();
        Scanner sc = new Scanner(System.in);
        System.out.println("\t\t\t\t Welcome to Library Management System\t\t\t\t");
        System.out.println();
        System.out.println("1.  ADMIN ");
        System.out.println("2.  Search Books/Books Issue");
        System.out.println("3.  Books return");
        System.out.println("4.  Exit");
        System.out.print("Enter your choice : ");
        ch = sc.nextInt();
        sc.nextLine();
        System.out.println("------------------------------------------------");
        while (true) {
            switch (ch) {

                case 1: {

                    String userid;
                    String password;
                    System.out.print("Enter userid : ");
                    userid = sc.nextLine();
                    System.out.print("Enter password : ");
                    password = sc.nextLine();
                    try {
                        Connection con = getConnection();
                        Statement st = con.createStatement();
                        PreparedStatement ps = con.prepareStatement("select * from admin where userid=? and password=?");
                        ps.setString(1, userid);
                        ps.setString(2, password);
                        ResultSet rs = ps.executeQuery();
                        if (rs.next()) {
                            int ach;
                            System.out.println("1.  Books");
                            System.out.println("2.  Members ");
                            System.out.println("3.  Exit");
                            System.out.println();
                            System.out.print("Enter you choice : ");
                            ach = sc.nextInt();


                                switch (ach) {
                                    case 1: {
                                        System.out.println("------------------------------------------------");
                                        int bch;
                                        System.out.println("1. Add Book");
                                        System.out.println("2. Update Book");
                                        System.out.println("3. Delete Book");
                                        System.out.println("4. View Books");
                                        System.out.println("5. Exit");
                                        System.out.println();
                                        System.out.print("Enter your choice : ");
                                        bch = sc.nextInt();
                                        System.out.print("------------------------------------------------");
                                        switch (bch) {
                                            case 1: {
                                                try {

                                                    book.addBook();
                                                } catch (Exception e) {
                                                    System.out.println(e.getMessage());
                                                }
                                                break;
                                            }
                                            case 2: {
                                                try {
                                                    book.updateBook();
                                                } catch (Exception e) {
                                                    System.out.println(e.getMessage());
                                                }
                                                break;
                                            }
                                            case 3: {
                                                try {
                                                    book.deleteBooks();
                                                } catch (Exception e) {
                                                    System.out.println(e.getMessage());
                                                }
                                                break;
                                            }
                                            case 4: {
                                                try {
                                                    book.viewBooks();

                                                } catch (Exception e) {
                                                    System.out.println(e.getMessage());
                                                }
                                                break;
                                            }
                                            case 5: {
                                                System.exit(0);
                                                break;
                                            }
                                        }
                                        break;

                                    }
                                    case 2: {
                                        System.out.println("------------------------------------------------");
                                        int mch;
                                        System.out.println("1. Add Member");
                                        System.out.println("2. Update Member");
                                        System.out.println("3. Delete Member");
                                        System.out.println("4. View Members");
                                        System.out.println("5. Exit");
                                        System.out.println();
                                        System.out.print("Enter your choice : ");
                                        mch = sc.nextInt();
                                        System.out.println("------------------------------------------------");

                                        switch (mch) {
                                            case 1: {
                                                try {

                                                    member.addMember();
                                                } catch (Exception e) {
                                                    System.out.println(e.getMessage());
                                                }
                                                break;
                                            }
                                            case 2: {
                                                try {
                                                    member.updateMember();
                                                } catch (Exception e) {
                                                    System.out.println(e.getMessage());
                                                }
                                                break;
                                            }
                                            case 3: {
                                                try {
                                                    member.deleteMember();
                                                } catch (Exception e) {
                                                    System.out.println(e.getMessage());
                                                }
                                                break;
                                            }
                                            case 4: {
                                                try {
                                                    member.viewMembers();
                                                } catch (Exception e) {
                                                    System.out.println(e.getMessage());
                                                }
                                                break;
                                            }
                                            case 5: {
                                                System.exit(0);
                                                break;
                                            }
                                        }
                                        break;
                                    }
                                    case 3: {
                                        System.exit(0);
                                        break;
                                    }

                                }

                        } else {
                            System.out.println("Invalid Credentials");
                        }
                        con.close();
                        rs.close();
                        ps.close();
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 2: {
                    System.out.println("------------------------------------------------");
                    System.out.println("1.Search Books");
                    System.out.println("2. Books Issue");
                    System.out.println("3. Exit");
                    System.out.println();
                    System.out.print("Enter your choice : ");
                    int bi = sc.nextInt();
                    System.out.println("------------------------------------------------");


                        switch (bi) {
                            case 1: {
                                System.out.println("1. Search Books by Id");
                                System.out.println("2. Search book by Title");
                                System.out.println("3. Search Books by Author");
                                System.out.println("4. Search Books by Category");
                                System.out.println("5. View All Books");
                                System.out.println("6. Exit");
                                System.out.println();
                                System.out.print("Enter your choice : ");
                                int sb = sc.nextInt();
                                System.out.println("----------------------------------------------");
                                switch (sb) {

                                    case 1: {
                                        try {
                                            search.searchBooksById();

                                        } catch (Exception e) {
                                            System.out.println(e.getMessage());
                                        }

                                        break;
                                    }
                                    case 2: {
                                        try {
                                            search.searchBooksByName();

                                        } catch (Exception e) {
                                            System.out.println(e.getMessage());
                                        }

                                        break;
                                    }
                                    case 3: {
                                        try {
                                            search.searchBooksByAuthor();
                                        } catch (Exception e) {
                                            System.out.println(e.getMessage());
                                        }

                                        break;
                                    }
                                    case 4: {
                                        try {
                                            search.searchBooksByCategory();
                                        } catch (Exception e) {
                                            System.out.println(e.getMessage());
                                        }
                                        break;
                                    }
                                    case 5: {
                                        try {
                                            search.viewallBooks();
                                        } catch (Exception e) {
                                            System.out.println(e.getMessage());
                                        }
                                        break;
                                    }
                                    case 6: {
                                        System.exit(0);
                                        break;
                                    }
                                }
                                break;
                            }
                            case 2: {
                                System.out.println("------------------------------------------------");
                                try {
                                    borrow.issueBook();
                                } catch (Exception e) {
                                    System.out.println(e.getMessage());
                                }

                                break;
                            }

                            case 3: {
                                System.exit(0);
                                break;
                            }

                        }

                        break;

                }
                    case 3: {
                        System.out.println("------------------------------------------------");
                        try {
                            booksreturn.returnBook();

                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }

                    }

                    case 4: {

                        System.exit(0);
                        break;
                    }


                }


            }
        }
    }
