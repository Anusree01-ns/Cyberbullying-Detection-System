from flask import *
from database import *

cybercell=Blueprint("cybercell",__name__)

@cybercell.route("/cybercell")
def cybercell_home():
    return render_template("cybercell.html")

@cybercell.route("/cy_view_user",methods=['post','get'])
def cy_view_user():
    data={}
    qry="select * from  user"
    res=select(qry)

    print(res,"___________-")

    data['view']=res

    return render_template("cybercell_view_user.html",data=data)

@cybercell.route("/cy_view_comments")
def cy_view_comments():
    id=request.args['id']
    data={}

    a="select * from comment inner join user using (user_id) where post_id='%s'"%(id)
    data['com']=select(a)



    return render_template("cy_view_comments.html",data=data)



@cybercell.route("/view_bullying_comments",methods=['post','get'])
def view_bullying_comments():
    data={}
    qry="select * from  comment"
    res=select(qry)

    print(res,"___________-")

    data['view']=res

    return render_template("view_bullying_comments.html",data=data)


@cybercell.route("/view_bullying_user",methods=['post','get'])
def view_bullying_user():
    data={}
    id=request.args['id']
    qry="select * from  user where user_id='%s'"%(id)
    res=select(qry)

    print(res,"___________-")

    data['view']=res

    return render_template("view_bullying_user.html",data=data)


@cybercell.route("/cybercell_view_post",methods=['post','get'])
def cybercell_view_post():
    data={}
    qry="SELECT post.post_id,post.post,post.path,post.date, user.user_id, user.fname FROM `post` INNER JOIN `user` USING(user_id) ORDER BY post.date DESC, post.time DESC"
    res=select(qry)

    print(res,"___________-")

    data['view']=res

    return render_template("cybercell_view_post.html",data=data)


@cybercell.route("/send_report",methods=['post','get'])
def send_report ():
    data={}
    qry="SELECT * FROM report ORDER BY TIME DESC"

    res=select(qry)

    id=request.args['id']

    data['view']=res

    print(data,"___________-")
    

    if 'submit' in request.form:
        desc=request.form['report']
        print(desc,"//////////////")

        qry1="select * from report where user_id='%s'"%(id)
        res1=select(qry1)
        if res1:
            return '<script>alert("already Reported");window.location="/view_bullying_comments"</script>'
        else:

            qry="insert into report values(null,'%s','%s',curdate(),curtime())"%(id,desc)
            insert(qry)

            return '<script>alert("Updated");window.location="/view_bullying_comments"</script>'


    return render_template("send_report.html",data=data)


@cybercell.route("/cy_blocked_users",methods=['post','get'])
def cy_blocked_users():
    data={}
    qry="select * from  user inner join login using(login_id) where usertype='blocked'"
    res=select(qry)

    print(res,"___________-")

    data['view']=res

    return render_template("cy_blocked_users.html",data=data)