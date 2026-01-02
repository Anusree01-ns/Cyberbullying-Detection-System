from  flask import *
from database import *

admin=Blueprint("admin",__name__)
 

@admin.route("/admin")
def admin_home():
    return render_template("admin.html")

@admin.route("/view_user",methods=['post','get'])
def view_users():
    data={}
    qry="select * from  user"
    res=select(qry)

    print(res,"___________-")

    data['view']=res

    return render_template("view_user.html",data=data)

@admin.route("/manage_cybercell",methods=['post','get'])
def cybercell():
    if 'submit' in request.form:
        fname=request.form['name']
        mail=request.form['gmail']
        phn=request.form['phone']
        usename=request.form['username']
        passw=request.form['password']
        reg_no = request.form['reg_no']

        qry_check = "SELECT * FROM login WHERE username='%s'" % (usename)
        res_check = select(qry_check)

        if res_check:
            return '<script>alert("Username already exists! Choose a different one.");window.location="/manage_cybercell"</script>'

        qry="insert into login values(null,'%s','%s','cybercell')"%(usename,passw)
        res=insert(qry)
        qry1 = "insert into cybercell values(null, '%s', '%s', '%s', '%s', '%s')" % (res, fname, mail, phn, reg_no)
        insert(qry1)
        return '<script>alert("Submitted");window.location="/manage_cybercell"</script>'

    data={}
    qry="select * from  cybercell"
    res=select(qry)

    print(res,"___________-")

    data['view']=res

    if 'action' in request.args:
        action=request.args['action']
        id=request.args['id']

        if action == 'update':
            qry2="select * from cybercell where cybercell_id='%s'"%(id)
            res2=select(qry2)
            if res2:
                data['up']=res2

                if 'update' in request.form:
                    name=request.form['name']
                    email=request.form['gmail']
                    phone=request.form['phone']
                    reg_no = request.form['reg_no']

                    qry3 = "update cybercell set name='%s', email='%s', phone='%s', reg_no='%s' where cybercell_id='%s'" % (name, email, phone, reg_no, id)
                    return '<script>alert("Updated");window.location="/manage_cybercell"</script>'


        if action == 'delete':
            qry_get_login_id = "SELECT login_id FROM cybercell WHERE cybercell_id='%s'" % (id)
            res_login = select(qry_get_login_id)

            if res_login:
                login_id = res_login[0]['login_id']

                qry_delete_cybercell = "DELETE FROM cybercell WHERE cybercell_id='%s'" % (id)
                insert(qry_delete_cybercell)

                qry_delete_login = "DELETE FROM login WHERE login_id='%s'" % (login_id)
                insert(qry_delete_login)
            return '<script>alert("Deleted");window.location="/manage_cybercell"</script>'

            
    return render_template("manage_cybercell.html",data=data)
    
@admin.route("/view_posts",methods=['post','get'])
def view_posts():
    data={}
    qry="SELECT post.post_id,post.post,post.path,post.date, user.user_id, user.fname FROM `post` INNER JOIN `user` USING(user_id) ORDER BY post.date DESC, post.time DESC"

    res=select(qry)

    print(res,"___________-")

    data['view']=res

    return render_template("view_posts.html",data=data)


@admin.route("/view_comment")
def view_comment():
    id=request.args['id']
    data={}

    a="select * from comment inner join user using (user_id) where post_id='%s'"%(id)
    data['com']=select(a)



    return render_template("view_comment.html",data=data)




@admin.route("/view_complaints",methods=['post','get'])
def view_complaints():
    data={}
    qry="select * from  complaint  where reply='pending'"
    res=select(qry)

    print(res,"___________-")

    data['view']=res

    return render_template("view_complaints.html",data=data)


@admin.route("/manage_notification",methods=['post','get'])
def manage_notification():
    data={}
    qry="select * from  notification ORDER BY date DESC, time DESC"
    res=select(qry)

    print(res,"___________-")
    data['view']=res

    if 'submit' in request.form:
        ttle=request.form['title']
        desc=request.form['description']
        qry="insert into notification values(null,'%s','%s',curdate(),curtime())"%(ttle,desc)
        insert(qry)
        return '<script>alert("Submitted");window.location="/manage_notification"</script>'
 


    if 'action' in request.args:
        action=request.args['action']
        id=request.args['id']

        if action == 'update':
            qry1="select * from notification where notification_id='%s'"%(id)
            res1=select(qry1)
            if res1:
                data['up']=res1

                if 'update' in request.form:
                    ttle=request.form['title']
                    desc=request.form['description']
                    
                    qry2="update notification set title='%s',description='%s',date=curdate(),time=curtime() where notification_id='%s'"%(ttle,desc,id)
                    res1=update(qry2)
                    return '<script>alert("Updated");window.location="/manage_notification"</script>'
                    # return redirect(url_for('admin.manage_notification'))


        if action == 'delete':
            qry2="delete from notification where notification_id='%s'"%(id)
            res1=select(qry2)
            return '<script>alert("Deleted");window.location="/manage_notification"</script>'

    return render_template("manage_notification.html",data=data)



@admin.route("/view_report",methods=['post','get'])
def view_report():
    data={}
    qry="SELECT * FROM  report INNER JOIN USER USING(user_id) ORDER BY reported_date DESC, time DESC"
    res=select(qry)
    # print(res,"___________-")

    data['view']=res

    return render_template("view_report.html",data=data)

@admin.route("/send_reply",methods=['post','get'])
def send_reply():
    id=request.args['id']

    if 'submit' in request.form:
        reply=request.form['reply']
        qry="update complaint set reply='%s' where complaint_id='%s'"%(reply,id)
        update(qry)
        return '<script>alert("Updated");window.location="/view_complaints"</script>'

        
    

    return render_template("send_reply.html")

@admin.route("/blocked_users",methods=['post','get'])
def blocked_user():
    data={}
    qry="select * from  user inner join login using(login_id) where usertype='blocked'"
    res=select(qry)

    print(res,"___________-")

    data['view']=res

    return render_template("blocked_user.html",data=data)
