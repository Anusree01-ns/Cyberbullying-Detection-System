from flask import *
from database import *

public=Blueprint('public',__name__)

@public.route("/")
def home():
    return render_template("home.html")

@public.route("/login",methods=['post','get'])
def login():
    if 'submit' in request.form:
        uname= request.form['username']
        psw= request.form['password']

        qry="select * from login where username='%s' and password='%s'"%(uname,psw)
        res=select(qry)

        print(res,"///////////")

        if res:

            session['log']=res[0]['login_id']

            # print(session['lid'],"//////////lid")


            # print(res)

            if res[0]['usertype']=='user':
                a="SELECT * FROM user WHERE login_id='%s'"%(session['log'])
                qa=select(a)
                if qa:
                    session['rid']=qa[0]['reg_id']
                    return redirect(url_for('user.user_home'))

                #print(session['rid'],"////////rid")
               
            elif res[0]['usertype']=='admin':
                return redirect(url_for('admin.admin_home'))
            
            elif res[0]['usertype']=='cybercell':
                return redirect(url_for('cybercell.cybercell_home'))


    
    return render_template("login.html")

@public.route("/user",methods=['post','get'])
def users():
    if 'submit' in request.form:
        fname=request.form['fname']
        lname=request.form['lname']
        plce=request.form['Place']
        phn=request.form['phone']
        mail=request.form['gmail']
        gndr=request.form['gender']
        usename=request.form['username']
        passw=request.form['password']

        qry="insert into login values(null,'%s','%s','user')"%(usename,passw)
        res=insert(qry)
        qry1="insert into user values(null,'%s','%s','%s','%s','%s','%s','%s')"%(res,fname,lname,plce,phn,mail,gndr)
        insert(qry1)
        return '<script>alert("Successfully Registered");window.location="/login"</script>'
    return render_template("user.html")

