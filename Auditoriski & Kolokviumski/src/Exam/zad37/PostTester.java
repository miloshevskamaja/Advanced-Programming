package Exam.zad37;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

class Comment{
    String username;
    String commentId;
    String content;
    String replyToId;
    List<Comment> replies;
    Integer likes;

    public Comment(String username, String commentId, String content, String replyToId) {
        this.username = username;
        this.commentId = commentId;
        this.content = content;
        this.replyToId = replyToId;
        this.likes=0;
        //if(!(replyToId==null))
        replies=new ArrayList<>();
    }

    public String getCommentId() {
        return commentId;
    }

    public void setLikes(Integer likes) {
        this.likes = likes;
    }

    public Integer getLikes() {
        return likes;
    }

    public Integer getAllLikes(){
        int likes=getLikes();
        for(Comment reply:replies){
            likes+= reply.getLikes();
        }
        return likes;
    }

    public List<Comment> getReplies() {
        return replies;
    }

    public Comment findCommentById(String id){
        if(this.commentId.equals(id)){
            return this;
        }
        for(Comment r: replies){
            Comment found = r.findCommentById(id);
            if(found!=null){
                return found;
            }
        }
        return null;
    }

    public String toString(int depth){
        int indentSize = 8 + (depth -1) *4;
        String indent =" ".repeat(indentSize);

        StringBuilder sb = new StringBuilder();
        sb.append(indent).append(String.format("Comment: %s\n",content));
        sb.append(indent).append(String.format("Written by: %s\n",username));
        sb.append(indent).append(String.format("Likes: %d\n",getLikes()));

        replies=replies.stream().sorted(Comparator.comparing(Comment::getAllLikes).reversed()).collect(Collectors.toList());


        for(Comment reply : replies){
            sb.append(reply.toString(depth+1));
        }

        return sb.toString();
    }

    @Override
    public String toString() {
        return toString(1);
    }
}

class Post{
    String username;
    String postContent;
    List<Comment> comments;

    public Post(String username, String postContent) {
        this.username = username;
        this.postContent = postContent;
        this.comments=new ArrayList<>();
    }
    public void addComment(String username, String commentId, String content, String replyToId){
        Comment comment=new Comment(username,commentId,content,replyToId);
        if(replyToId==null)
            comments.add(comment);
        else{
            Comment comment1=null;
            for(Comment c:comments){
                comment1=c.findCommentById(replyToId);
                if(comment1 != null) break;
            }
            if(comment1!=null)
                comment1.getReplies().add(comment);
        }
    }
    public void likeComment (String commentId){
        Comment comment=null;
        for(Comment c:comments){
            comment=c.findCommentById(commentId);
            if(comment != null) break;
        }
        if(comment!=null){
            comment.setLikes(comment.getLikes()+1);
        }
    }

    @Override
    public String toString() {
        comments=comments.stream().sorted(Comparator.comparing(Comment::getAllLikes).reversed()).collect(Collectors.toList());
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Post: %s\n",postContent));
        sb.append(String.format("Written by: %s\n", username));
        sb.append("Comments:\n");
        for(Comment c:comments){
            sb.append(c.toString());
        }
        return sb.toString();
    }
}

public class PostTester {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String postAuthor = sc.nextLine();
        String postContent = sc.nextLine();

        Post p = new Post(postAuthor, postContent);

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] parts = line.split(";");
            String testCase = parts[0];

            if (testCase.equals("addComment")) {
                String author = parts[1];
                String id = parts[2];
                String content = parts[3];
                String replyToId = null;
                if (parts.length == 5) {
                    replyToId = parts[4];
                }
                p.addComment(author, id, content, replyToId);
            } else if (testCase.equals("likes")) { //likes;1;2;3;4;1;1;1;1;1 example
                for (int i = 1; i < parts.length; i++) {
                    p.likeComment(parts[i]);
                }
            } else {
                System.out.println(p);
            }

        }
    }
}
